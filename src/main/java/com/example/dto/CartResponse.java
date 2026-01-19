package com.example.dto;

import java.util.List;

public class CartResponse {
    private List<CartProductDto> products;
    private Double totalPrice;

    public CartResponse() {}

    public CartResponse(List<CartProductDto> products, Double totalPrice) {
        this.products = products;
        this.totalPrice = totalPrice;
    }

    public List<CartProductDto> getProducts() {
        return products;
    }
    public void setProducts(List<CartProductDto> products) {
        this.products = products;
    }
    public Double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
