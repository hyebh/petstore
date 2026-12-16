package com.petstore.web;

import com.petstore.bean.Breed;
import com.petstore.bean.Category;
import com.petstore.bean.Pet;
import com.petstore.dao.CategoryDao;
import com.petstore.dao.PetDao;
import com.petstore.util.BreedUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/index")
public class IndexServlet extends HttpServlet {

    /** 首页每个分类最多陈列几件（首页是橱窗，不是仓库） */
    private static final int HOME_SIZE = 4;
    /** 每个楼层下方展示几个子品种 */
    private static final int BREED_SIZE = 3;
    /** 轮播大图用到的图片，用来把图片链接到对应商品的详情页 */
    private static final String[] BANNER_PHOTOS = {"cat2.jpg", "dog2.jpg", "fish2.jpg"};

    private final CategoryDao categoryDao = new CategoryDao();
    private final PetDao petDao = new PetDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Category> categories = categoryDao.findAll();
        List<Pet> pets = petDao.findAll();

        Map<Integer, List<Pet>> hotMap = new LinkedHashMap<>();
        Map<Integer, List<Breed>> breedMap = new LinkedHashMap<>();
        Map<String, Integer> bannerMap = new HashMap<>();
        Map<Integer, Integer> seqMap = new HashMap<>();

        for (Category c : categories) {
            hotMap.put(c.getCategoryId(), new ArrayList<Pet>());
            breedMap.put(c.getCategoryId(), new ArrayList<Breed>());
        }

        for (Pet p : pets) {
            int cid = p.getCategoryId();
            Integer old = seqMap.get(cid);
            int no = (old == null ? 0 : old) + 1;   // 该分类中的第几件
            seqMap.put(cid, no);

            // 前 4 件进上层热门橱窗
            List<Pet> hot = hotMap.get(cid);
            if (hot != null && no <= HOME_SIZE) {
                hot.add(p);
            }
            // 第 5 件起按品种陈列，每层取 3 个
            List<Breed> breeds = breedMap.get(cid);
            if (breeds != null && no > HOME_SIZE && breeds.size() < BREED_SIZE) {
                breeds.add(new Breed(BreedUtil.nameOf(cid, no), p));
            }
            // 轮播大图对应的商品，供 JSP 生成图片链接
            for (String photo : BANNER_PHOTOS) {
                if (photo.equals(p.getPhoto())) {
                    bannerMap.put(photo, p.getId());
                }
            }
        }

        req.setAttribute("categories", categories);
        req.setAttribute("hotMap", hotMap);
        req.setAttribute("breedMap", breedMap);
        req.setAttribute("bannerMap", bannerMap);
        req.getRequestDispatcher("/WEB-INF/jsp/index.jsp").forward(req, resp);
    }
}
