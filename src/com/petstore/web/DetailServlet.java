package com.petstore.web;

import com.petstore.bean.Category;
import com.petstore.bean.Pet;
import com.petstore.dao.CategoryDao;
import com.petstore.dao.PetDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final PetDao petDao = new PetDao();
    private final CategoryDao categoryDao = new CategoryDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String param = request.getParameter("id");
        // 只接受纯数字，避免 parseInt 抛 NumberFormatException
        Pet pet = (param != null && param.matches("\\d+"))
                ? petDao.findById(Integer.parseInt(param)) : null;
        if (pet == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "宠物不存在");
            return;
        }
        // 面包屑要显示分类名称，按 categoryId 找到对应分类
        List<Category> categories = categoryDao.findAll();
        for (Category c : categories) {
            if (c.getCategoryId() == pet.getCategoryId()) {
                request.setAttribute("categoryName", c.getName());
                break;
            }
        }
        request.setAttribute("pet", pet);
        request.getRequestDispatcher("/WEB-INF/jsp/detail.jsp").forward(request, response);
    }
}
