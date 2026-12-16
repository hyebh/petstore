package com.petstore.bean;

/**
 * 品种展示项：品种名 + 该品种的一件商品。
 */
public class Breed {
    private String name;
    private Pet pet;

    public Breed() {
    }

    public Breed(String name, Pet pet) {
        this.name = name;
        this.pet = pet;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }
}
