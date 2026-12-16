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
 * 注册控制器：GET 显示注册页，POST 校验并写入 account 表。
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final AccountDao accountDao = new AccountDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = trim(request.getParameter("username"));
        String password = request.getParameter("password");
        String repassword = request.getParameter("repassword");
        if (password == null) {
            password = "";
        }
        if (repassword == null) {
            repassword = "";
        }

        String error = null;
        if (!username.matches("[A-Za-z0-9_]{3,20}")) {
            error = "用户名需为 3-20 位字母、数字或下划线";
        } else if (password.length() < 6 || password.length() > 20) {
            error = "密码长度需为 6-20 位";
        } else if (!password.equals(repassword)) {
            error = "两次输入的密码不一致";
        } else if (accountDao.exists(username)) {
            error = "该用户名已被注册，换一个试试";
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(request, response);
            return;
        }

        Account account = new Account();
        account.setUsername(username);
        // 只把摘要存进数据库，明文密码不落库
        account.setPassword(PasswordUtil.hash(password, username));
        accountDao.save(account);

        // 注册成功直接登录，省去再输一遍密码
        HttpSession session = request.getSession();
        session.setAttribute("user", accountDao.findByUsername(username));
        response.sendRedirect(request.getContextPath() + "/index");
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
