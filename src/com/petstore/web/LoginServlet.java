package com.petstore.web;

import com.petstore.bean.Account;
import com.petstore.dao.AccountDao;
import com.petstore.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录控制器：GET 显示登录页，POST 校验账号密码。
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final AccountDao accountDao = new AccountDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = trim(request.getParameter("username"));
        String password = request.getParameter("password");
        if (password == null) {
            password = "";
        }

        String error = null;
        if (username.isEmpty() || password.isEmpty()) {
            error = "用户名和密码不能为空";
        }

        Account account = null;
        if (error == null) {
            account = accountDao.findByUsername(username);
            if (account == null
                    || !account.getPassword().equals(PasswordUtil.hash(password, username))) {
                // 不区分"用户不存在"和"密码错误"，避免别人用登录页试探哪些用户名已注册
                error = "用户名或密码不正确";
            }
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
            return;
        }

        // 登录成功：把账户放进 session，页面顶部就能显示"你好，xxx"
        HttpSession session = request.getSession();
        session.setAttribute("user", account);
        // 管理员直接进后台，普通用户回前台首页
        String target = account.isAdmin() ? "/admin/index" : "/index";
        response.sendRedirect(request.getContextPath() + target);
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
