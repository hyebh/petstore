package com.petstore.bean;

import java.math.BigDecimal;

public class Pet {
    private int id;
    private int categoryId;
    private String title;
    private String tag;
    private String photo;
    private BigDecimal price;
    private int stock;
    private String descs;

    public Pet() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getDescs() { return descs; }
    public void setDescs(String descs) { this.descs = descs; }
}
