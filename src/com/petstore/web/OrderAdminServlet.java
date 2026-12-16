package com.petstore.web;

import com.petstore.dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 后台订单管理：查看全部订单，把待发货改成已发货 / 已完成。
 */
@WebServlet("/admin/order")
public class OrderAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final OrderDao orderDao = new OrderDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String id = request.getParameter("id");
        String to = request.getParameter("to");

        if ("status".equals(action) && id != null && id.matches("\\d+")
                && to != null && to.matches("[12]")) {
            orderDao.updateStatus(Integer.parseInt(id), Integer.parseInt(to));
            response.sendRedirect(request.getContextPath() + "/admin/order");
            return;
        }

        request.setAttribute("orders", orderDao.findAll());
        request.getRequestDispatcher("/WEB-INF/jsp/admin/order.jsp").forward(request, response);
    }
}
