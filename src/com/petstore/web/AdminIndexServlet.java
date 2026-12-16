package com.petstore.web;

import com.petstore.dao.AccountDao;
import com.petstore.dao.CategoryDao;
import com.petstore.dao.OrderDao;
import com.petstore.dao.PetDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 后台首页：只做统计与最近订单，进入后台的第一眼概览。
 */
@WebServlet("/admin/index")
public class AdminIndexServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CategoryDao categoryDao = new CategoryDao();
    private final PetDao petDao = new PetDao();
    private final OrderDao orderDao = new OrderDao();
    private final AccountDao accountDao = new AccountDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("categoryCount", categoryDao.findAll().size());
        request.setAttribute("petCount", petDao.findAll().size());
        request.setAttribute("orderCount", orderDao.findAll().size());
        request.setAttribute("userCount", accountDao.findAll().size());
        request.setAttribute("orders", orderDao.findAll());
        request.getRequestDispatcher("/WEB-INF/jsp/admin/index.jsp").forward(request, response);
    }
}
