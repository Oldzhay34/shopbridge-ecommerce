package com.example.dto;

public class AdminOrderProductDto {
    private String name;
    private String picture;
    private Integer quantity;

    public AdminOrderProductDto() {}

    public AdminOrderProductDto(String name, String picture, Integer quantity) {
        this.name = name;
        this.picture = picture;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPicture() {
        return picture;
    }
    public void setPicture(String picture) {
        this.picture = picture;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
