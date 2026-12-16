package com.petstore.web;

import com.petstore.bean.Account;
import com.petstore.bean.Cart;
import com.petstore.bean.Order;
import com.petstore.dao.AccountDao;
import com.petstore.dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 订单控制器：
 * action=confirm 显示订单确认页（不写库）
 * action=submit  真正生成订单，随后清空购物车
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final OrderDao orderDao = new OrderDao();
    private final AccountDao accountDao = new AccountDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handle(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handle(request, response);
    }

    private void handle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            // 下单必须知道是谁买的，没有登录就去登录页
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // 订单详情要在"购物车是否为空"之前判断：下单后购物车已经清空，
        // 如果先判断购物车，用户在用户中心点订单详情就会被弹回购物车页
        if ("detail".equals(request.getParameter("action"))) {
            detail(request, response, user);
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        String action = request.getParameter("action");
        if ("submit".equals(action)) {
            submit(request, response, session, user, cart);
        } else {
            // 默认就是"确认"，把购物车原样交给确认页显示，此时数据库还没有任何变化
            request.getRequestDispatcher("/WEB-INF/jsp/orderconfirm.jsp").forward(request, response);
        }
    }

    /**
     * 订单详情：按订单号查一张订单，连它自己的明细一起显示。
     * 关键在于查询时同时带上 userid，SQL 里写 where orderid = ? and userid = ?，
     * 别人把地址栏的订单号改成别的数字，查出来的结果是 null，直接被送回用户中心。
     */
    private void detail(HttpServletRequest request, HttpServletResponse response, Account user)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        Order order = null;
        if (id != null && id.matches("\\d+")) {
            order = orderDao.findById(Integer.parseInt(id), user.getUserId());
        }
        if (order == null) {
            response.sendRedirect(request.getContextPath() + "/user");
            return;
        }
        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/jsp/orderdetail.jsp").forward(request, response);
    }

    private void submit(HttpServletRequest request, HttpServletResponse response,
                        HttpSession session, Account user, Cart cart)
            throws IOException {

        // 地址为空时用确认页填写的地址补上，同时写回账户，下次不用再填
        String addr = user.getAddr();
        if (addr == null || addr.trim().isEmpty()) {
            addr = request.getParameter("addr");
            if (addr != null && !addr.trim().isEmpty()) {
                addr = addr.trim();
                accountDao.updateAddr(user.getUserId(), addr);
                user.setAddr(addr);
            }
        }

        int orderId = orderDao.create(user.getUserId(), cart);
        cart.clear();                       // 下单成功，购物车清空
        response.sendRedirect(request.getContextPath() + "/user?order=" + orderId);
    }
}
