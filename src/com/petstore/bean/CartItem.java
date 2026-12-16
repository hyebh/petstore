package com.petstore.bean;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 购物车中的一项：一件宠物商品 + 数量 + 小计。
 */
public class CartItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Pet pet;
    private int quantity = 1;

    public CartItem(Pet pet) {
        this.pet = pet;
    }

    public Pet getPet() {
        return pet;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /** 小计 = 单价 × 数量，用 BigDecimal 避免浮点误差 */
    public BigDecimal getSubtotal() {
        if (pet == null || pet.getPrice() == null) {
            return BigDecimal.ZERO;
        }
        return pet.getPrice().multiply(new BigDecimal(quantity));
    }
}
