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

/**
 * 商品列表控制器：导航栏点"猫/狗/鸟/鱼"和搜索框都进这里。
 * 有 categoryId 就查该分类全部宠物，有关键字就模糊查，两者都没有就查全部。
 */
@WebServlet("/list")
public class ListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final CategoryDao categoryDao = new CategoryDao();
    private final PetDao petDao = new PetDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories = categoryDao.findAll();

        String categoryId = request.getParameter("categoryId");
        String keyword = request.getParameter("keyword");
        if (keyword != null) {
            keyword = keyword.trim();
            if ("请输入关键字".equals(keyword)) {   // 输入框里的提示文字不算关键字
                keyword = "";
            }
        }

        List<Pet> pets;
        String title;
        if (keyword != null && !keyword.isEmpty()) {
            pets = petDao.findByKeyword(keyword);
            title = "搜索“" + keyword + "”";
        } else if (categoryId != null && categoryId.matches("\\d+")) {
            int cid = Integer.parseInt(categoryId);
            pets = petDao.findByCategory(cid);
            title = nameOf(categories, cid);
        } else {
            pets = petDao.findAll();
            title = "全部宠物";
        }

        request.setAttribute("categories", categories);
        request.setAttribute("pets", pets);
        request.setAttribute("listTitle", title);
        request.setAttribute("keyword", keyword);
        request.setAttribute("categoryId", categoryId);
        request.getRequestDispatcher("/WEB-INF/jsp/list.jsp").forward(request, response);
    }

    /** 把分类编号换成分类名，找不到就显示"全部宠物" */
    private String nameOf(List<Category> categories, int id) {
        for (Category c : categories) {
            if (c.getCategoryId() == id) {
                return c.getName();
            }
        }
        return "全部宠物";
    }
}
