package com.petstore.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * 订单实体，对应 orders 表；items 是该订单的明细，来自 orderitem 表。
 */
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;

    private int orderId;
    private int userId;
    private Timestamp orderDate;
    private BigDecimal total;
    private int status;
    private String username;   // 后台订单列表用，取自 account 表，不存 orders
    private final List<OrderItem> items = new ArrayList<OrderItem>();

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    /** 把数据库里的数字状态翻译成页面上的文字 */
    public String getStatusText() {
        switch (status) {
            case 1:
                return "已发货";
            case 2:
                return "已完成";
            case 3:
                return "已取消";
            default:
                return "待发货";
        }
    }

    /** 订单里一共有几件商品 */
    public int getQuantitySum() {
        int sum = 0;
        for (OrderItem item : items) {
            sum += item.getQuantity();
        }
        return sum;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }
}
