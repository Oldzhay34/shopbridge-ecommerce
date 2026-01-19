package com.example.dto;

public class CartProductDto {
    private Long productId;
    private String name;
    private String description;
    private String picture;
    private Integer quantity;
    private Double price;

    public CartProductDto() {}

    public CartProductDto(Long productId, String name, String description,
                          String picture, Integer quantity, Double price) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.picture = picture;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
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
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
}
