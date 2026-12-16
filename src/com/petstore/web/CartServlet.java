package com.petstore.web;

import com.petstore.bean.Cart;
import com.petstore.bean.Pet;
import com.petstore.dao.PetDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 购物车控制器：一个 Servlet 处理三种动作。
 * action=add 加入，action=del 删除一行，action=clear 清空，没有 action 就显示购物车。
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final PetDao petDao = new PetDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {                       // 第一次访问时建一个空车
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        if (action == null || action.trim().isEmpty()) {
            request.getRequestDispatcher("/WEB-INF/jsp/cart.jsp").forward(request, response);
            return;
        }

        String param = request.getParameter("id");
        boolean valid = param != null && param.matches("\\d+");

        if ("add".equals(action) && valid) {
            Pet pet = petDao.findById(Integer.parseInt(param));
            if (pet != null) {                    // 商品不存在就当作什么都没发生
                cart.add(pet);
            }
        } else if ("del".equals(action) && valid) {
            cart.remove(Integer.parseInt(param));
        } else if ("update".equals(action) && valid) {
            // 修改数量：数量参数可能来自加减按钮，也可能来自输入框，先校验再转成整数
            String q = request.getParameter("quantity");
            if (q != null && q.trim().matches("-?\\d+")) {
                cart.setQuantity(Integer.parseInt(param), Integer.parseInt(q.trim()));
            }
        } else if ("clear".equals(action)) {
            cart.clear();
        }

        // 改完重定向回购物车页，避免用户按 F5 重复加购
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
