package com.petstore.web;

import com.petstore.bean.Pet;
import com.petstore.dao.CategoryDao;
import com.petstore.dao.PetDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * 后台宠物管理：列表（可按分类筛选）、新增、修改、删除。
 * 新增/修改时图片以文件方式上传，由本 Servlet 存到 webapp/petimg 下。
 */
@WebServlet("/admin/pet")
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,      // 单个文件最大 5MB
        maxRequestSize = 6 * 1024 * 1024    // 整个请求最大 6MB
)
public class PetAdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /** 允许上传的图片扩展名 */
    private static final String[] ALLOWED_EXT = {".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp"};

    private final PetDao petDao = new PetDao();
    private final CategoryDao categoryDao = new CategoryDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            delete(request, response);
            return;
        }
        String id = request.getParameter("id");
        if ("edit".equals(action) && id != null && id.matches("\\d+")) {
            request.setAttribute("editing", petDao.findById(Integer.parseInt(id)));
        }
        list(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String categoryId = request.getParameter("categoryId");
        String title = trim(request.getParameter("title"));
        String tag = trim(request.getParameter("tag"));
        String oldPhoto = trim(request.getParameter("photo"));   // 隐藏域：修改时原来的文件名
        String price = trim(request.getParameter("price"));
        String stock = trim(request.getParameter("stock"));
        String descs = trim(request.getParameter("descs"));

        String error = null;
        if (title.isEmpty()) {
            error = "宠物名称不能为空";
        } else if (categoryId == null || !categoryId.matches("\\d+")) {
            error = "请选择所属分类";
        } else if (!price.matches("\\d+(\\.\\d{1,2})?")) {
            error = "价格需为数字，最多两位小数";
        } else if (!stock.matches("\\d+")) {
            error = "库存需为整数";
        }

        // 处理上传的图片：有文件就存，没文件就沿用原来的（修改场景）
        String photo = oldPhoto;
        if (error == null) {
            try {
                String uploaded = savePhoto(request);
                if (uploaded != null) {
                    photo = uploaded;
                }
            } catch (IllegalArgumentException e) {
                error = e.getMessage();
            } catch (IllegalStateException e) {
                error = "图片超过 5MB，请压缩后再上传";
            }
        }
        if (error == null && photo.isEmpty()) {
            error = "请选择商品图片";
        }

        Pet p = new Pet();
        if (id != null && id.matches("\\d+")) {
            p.setId(Integer.parseInt(id));
        }
        if (categoryId != null && categoryId.matches("\\d+")) {
            p.setCategoryId(Integer.parseInt(categoryId));
        }
        p.setTitle(title);
        p.setTag(tag);
        p.setPhoto(photo);
        p.setPrice(price.isEmpty() ? BigDecimal.ZERO : new BigDecimal(price));
        p.setStock(stock.isEmpty() ? 0 : Integer.parseInt(stock));
        p.setDescs(descs);

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("editing", p);
            list(request, response);
            return;
        }

        if (p.getId() > 0) {
            if (!oldPhoto.isEmpty() && !oldPhoto.equals(photo)) {
                deletePhotoFile(request, oldPhoto);   // 换了图片，删掉此前上传的旧图
            }
            petDao.update(p);
        } else {
            petDao.save(p);
        }
        response.sendRedirect(request.getContextPath() + "/admin/pet");
    }

    /**
     * 把上传的图片写进 webapp/petimg 目录，返回保存后的文件名。
     * 没有上传文件时返回 null（调用方沿用原文件名）。
     */
    private String savePhoto(HttpServletRequest request) throws IOException, ServletException {
        Part part = request.getPart("photoFile");
        if (part == null || part.getSize() == 0) {
            return null;
        }
        String submitted = part.getSubmittedFileName();
        String ext = "";
        if (submitted != null) {
            int dot = submitted.lastIndexOf('.');
            if (dot >= 0) {
                ext = submitted.substring(dot).toLowerCase();
            }
        }
        boolean ok = false;
        for (String e : ALLOWED_EXT) {
            if (e.equals(ext)) {
                ok = true;
                break;
            }
        }
        if (!ok) {
            throw new IllegalArgumentException("只支持 jpg/jpeg/png/gif/bmp/webp 格式的图片");
        }

        // 用时间戳重命名，避免同名文件互相覆盖，也避开中文文件名带来的编码问题
        String fileName = "up_" + System.currentTimeMillis() + ext;

        String dir = getServletContext().getRealPath("/petimg");
        File dirFile = new File(dir);
        if (!dirFile.exists()) {
            dirFile.mkdirs();
        }
        part.write(new File(dirFile, fileName).getAbsolutePath());
        return fileName;
    }

    /** 删除此前上传的图片文件，只删本 Servlet 命名的 up_ 前缀文件，不碰原始素材 */
    private void deletePhotoFile(HttpServletRequest request, String photo) {
        if (!photo.startsWith("up_")) {
            return;
        }
        String dir = getServletContext().getRealPath("/petimg");
        File f = new File(dir, photo);
        if (f.exists()) {
            f.delete();
        }
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        if (id == null || !id.matches("\\d+")) {
            list(request, response);
            return;
        }
        try {
            petDao.delete(Integer.parseInt(id));
        } catch (RuntimeException e) {
            // 外键约束：这只宠物已经出现在历史订单里，删掉会让订单明细指向不存在的商品
            request.setAttribute("error", "该宠物已被订单引用，不能删除；可以改为把库存改成 0");
            list(request, response);
            return;
        }
        response.sendRedirect(request.getContextPath() + "/admin/pet");
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoryId = request.getParameter("categoryId");
        if (categoryId != null && categoryId.matches("\\d+")) {
            request.setAttribute("pets", petDao.findByCategory(Integer.parseInt(categoryId)));
        } else {
            request.setAttribute("pets", petDao.findAll());
        }
        request.setAttribute("categories", categoryDao.findAll());
        request.setAttribute("categoryId", categoryId);
        request.getRequestDispatcher("/WEB-INF/jsp/admin/pet.jsp").forward(request, response);
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
