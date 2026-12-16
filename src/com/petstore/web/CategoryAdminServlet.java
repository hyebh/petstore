package com.petstore.web;

import com.petstore.bean.Category;
import com.petstore.dao.CategoryDao;
import com.petstore.dao.PetDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 后台分类管理：一个 Servlet 管列表、新增、修改、删除四种操作。
 * action=save 有 id 是修改、没有 id 是新增；action=delete 删除；其余是列表。
 */
@WebServlet("/admin/category")
public class CategoryAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CategoryDao categoryDao = new CategoryDao();
    private final PetDao petDao = new PetDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            delete(request, response);
            return;
        }

        // 编辑时把待修改的分类查出来回填表单
        String id = request.getParameter("id");
        if ("edit".equals(action) && id != null && id.matches("\\d+")) {
            request.setAttribute("editing", categoryDao.findById(Integer.parseInt(id)));
        }
        list(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("categoryId");
        String name = trim(request.getParameter("name"));
        String description = trim(request.getParameter("description"));

        if (name.isEmpty()) {
            request.setAttribute("error", "分类名称不能为空");
            request.setAttribute("editing", buildCategory(id, name, description));
            list(request, response);
            return;
        }

        Category c = buildCategory(id, name, description);
        if (c.getCategoryId() > 0) {
            categoryDao.update(c);
        } else {
            categoryDao.save(c);
        }
        response.sendRedirect(request.getContextPath() + "/admin/category");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        if (id == null || !id.matches("\\d+")) {
            list(request, response);
            return;
        }
        int categoryId = Integer.parseInt(id);
        // 分类下还有宠物时不允许删除，否则这些宠物会失去分类
        if (!petDao.findByCategory(categoryId).isEmpty()) {
            request.setAttribute("error", "该分类下还有宠物，先删除或转移这些宠物再删分类");
            list(request, response);
            return;
        }
        categoryDao.delete(categoryId);
        response.sendRedirect(request.getContextPath() + "/admin/category");
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("categories", categoryDao.findAll());
        request.getRequestDispatcher("/WEB-INF/jsp/admin/category.jsp").forward(request, response);
    }

    private Category buildCategory(String id, String name, String description) {
        Category c = new Category();
        if (id != null && id.matches("\\d+")) {
            c.setCategoryId(Integer.parseInt(id));
        }
        c.setName(name);
        c.setDescription(description);
        return c;
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
