package com.petstore.bean;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单明细，对应 orderitem 表。
 * petTitle 与 petPhoto 不存库，是查询时连表带出来的，只为了方便页面显示。
 */
public class OrderItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private int orderId;
    private int petId;
    private int quantity;
    private BigDecimal unitPrice;
    private String petTitle;
    private String petPhoto;

    /** 明细小计 = 下单时的单价 × 数量 */
    public BigDecimal getSubtotal() {
        return unitPrice.multiply(new BigDecimal(quantity));
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getPetTitle() {
        return petTitle;
    }

    public void setPetTitle(String petTitle) {
        this.petTitle = petTitle;
    }

    public String getPetPhoto() {
        return petPhoto;
    }

    public void setPetPhoto(String petPhoto) {
        this.petPhoto = petPhoto;
    }
}
