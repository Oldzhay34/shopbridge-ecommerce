package com.example.dto;

public class ProductDto {
    private Long productId;
    private String name;
    private String description;
    private String picture;
    private Double price;
    private Integer stock;

    public ProductDto() {}

    public ProductDto(Long productId, String name, String description,
                      String picture, Double price, Integer stock) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.picture = picture;
        this.price = price;
        this.stock = stock;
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
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    public Integer getStock() {
        return stock;
    }
    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
