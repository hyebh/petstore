package com.petstore.dao;

import com.petstore.bean.Cart;
import com.petstore.bean.CartItem;
import com.petstore.bean.Order;
import com.petstore.bean.OrderItem;
import com.petstore.util.JDBCTools;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    /**
     * 下单：一个订单要写 orders 一行、orderitem 若干行，必须放在同一个事务里，
     * 否则出现"订单有了但明细没写进去"这种脏数据。
     *
     * @return 新订单的编号
     */
    public int create(int userId, Cart cart) {
        String sqlOrder = "insert into orders(userid, total, status) values(?, ?, 0)";
        String sqlItem = "insert into orderitem(orderid, petid, quantity, unitprice) values(?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = JDBCTools.getConnection();
            conn.setAutoCommit(false);            // 开事务

            int orderId;
            try (PreparedStatement ps = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setBigDecimal(2, cart.getTotal());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    orderId = rs.getInt(1);       // 自增主键回填，明细要用它做外键
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlItem)) {
                for (CartItem item : cart.getItems()) {
                    ps.setInt(1, orderId);
                    ps.setInt(2, item.getPet().getId());
                    ps.setInt(3, item.getQuantity());
                    ps.setBigDecimal(4, item.getPet().getPrice());
                    ps.addBatch();                // 批量插入，减少往返次数
                }
                ps.executeBatch();
            }

            conn.commit();
            return orderId;
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ignore) {
                    // 回滚失败只能记录，不能掩盖原始异常
                }
            }
            throw new RuntimeException("生成订单失败", e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception ignore) {
                    // 归还连接失败不影响业务结果
                }
            }
        }
    }

    /** 查某个用户的全部订单，按时间倒序，每张订单带上明细 */
    public List<Order> findByUser(int userId) {
        List<Order> orders = new ArrayList<Order>();
        String sql = "select * from orders where userid = ? order by orderdate desc, orderid desc";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("orderid"));
                    o.setUserId(rs.getInt("userid"));
                    o.setOrderDate(rs.getTimestamp("orderdate"));
                    o.setTotal(rs.getBigDecimal("total"));
                    o.setStatus(rs.getInt("status"));
                    orders.add(o);
                }
            }
            for (Order o : orders) {
                fillItems(conn, o);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询订单失败", e);
        }
        return orders;
    }

    /** 按编号查一张订单，同样校验归属，避免用别人的订单号看到别人的明细 */
    public Order findById(int orderId, int userId) {
        String sql = "select * from orders where orderid = ? and userid = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Order o = new Order();
                o.setOrderId(rs.getInt("orderid"));
                o.setUserId(rs.getInt("userid"));
                o.setOrderDate(rs.getTimestamp("orderdate"));
                o.setTotal(rs.getBigDecimal("total"));
                o.setStatus(rs.getInt("status"));
                fillItems(conn, o);
                return o;
            }
        } catch (Exception e) {
            throw new RuntimeException("查询订单详情失败", e);
        }
    }

    /** 后台用：查全部订单，连表带出下单账号名，按时间倒序 */
    public List<Order> findAll() {
        List<Order> orders = new ArrayList<Order>();
        String sql = "select o.*, a.username from orders o "
                + "left join account a on o.userid = a.userid "
                + "order by o.orderdate desc, o.orderid desc";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("orderid"));
                o.setUserId(rs.getInt("userid"));
                o.setOrderDate(rs.getTimestamp("orderdate"));
                o.setTotal(rs.getBigDecimal("total"));
                o.setStatus(rs.getInt("status"));
                o.setUsername(rs.getString("username"));
                orders.add(o);
            }
            for (Order o : orders) {
                fillItems(conn, o);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询全部订单失败", e);
        }
        return orders;
    }

    /** 后台发货/完成：只改状态，不改金额 */
    public void updateStatus(int orderId, int status) {
        String sql = "update orders set status = ? where orderid = ?";
        try (Connection conn = JDBCTools.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("修改订单状态失败", e);
        }
    }

    /** 连表取出订单明细，顺带把宠物名称和图片带出来给页面用 */
    private void fillItems(Connection conn, Order order) throws Exception {
        String sql = "select i.petid, i.quantity, i.unitprice, p.title, p.photo "
                + "from orderitem i left join pets p on i.petid = p.id "
                + "where i.orderid = ? order by i.petid";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getOrderId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderItem item = new OrderItem();
                    item.setOrderId(order.getOrderId());
                    item.setPetId(rs.getInt("petid"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setUnitPrice(rs.getBigDecimal("unitprice"));
                    item.setPetTitle(rs.getString("title"));
                    item.setPetPhoto(rs.getString("photo"));
                    order.addItem(item);
                }
            }
        }
    }

    /** 订单总额（下单时由购物车算好，这里留作校验用的工具方法） */
    public BigDecimal totalOf(List<OrderItem> items) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}
