package com.petstore.web;

import com.petstore.bean.Account;
import com.petstore.dao.OrderDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 用户中心：显示账户信息与该用户的全部订单。
 * 未登录时不能看，直接送去登录页。
 */
@WebServlet("/user")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final OrderDao orderDao = new OrderDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");
        if (user == null) {                            // 没登录，先去登录
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setAttribute("orders", orderDao.findByUser(user.getUserId()));
        request.getRequestDispatcher("/WEB-INF/jsp/usercenter.jsp").forward(request, response);
    }
}
