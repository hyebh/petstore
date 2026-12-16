package com.petstore.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 购物车：放在 session 里，按商品编号去重。
 * 同一个商品重复加入时只累加数量，不会出现两行相同的商品。
 */
public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;

    /** key 是商品编号，value 是对应的购物项；LinkedHashMap 保证添加顺序稳定 */
    private final Map<Integer, CartItem> items = new LinkedHashMap<Integer, CartItem>();

    /** 加入购物车：已存在则数量加 1；传入空对象时忽略 */
    public void add(Pet pet) {
        if (pet == null) {
            return;
        }
        CartItem item = items.get(pet.getId());
        if (item == null) {
            items.put(pet.getId(), new CartItem(pet));
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    /** 按商品编号删除一行 */
    public void remove(int petId) {
        items.remove(petId);
    }

    /**
     * 修改某一行的数量：数量小于 1 时直接删掉这一行，大于 99 时按 99 封顶。
     * 数量只存在 session 里，改完不需要写数据库，所以这里不需要任何 DAO 参与。
     */
    public void setQuantity(int petId, int quantity) {
        CartItem item = items.get(petId);
        if (item == null) {
            return;
        }
        if (quantity < 1) {
            items.remove(petId);
        } else {
            item.setQuantity(Math.min(quantity, 99));
        }
    }

    /** 清空购物车 */
    public void clear() {
        items.clear();
    }

    public Collection<CartItem> getItems() {
        return items.values();
    }

    /** 购物车里有多少种商品 */
    public int getCount() {
        return items.size();
    }

    /** 合计金额 */
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : items.values()) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}
