package com.example.model;

import jakarta.persistence.*;

@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Buyer buyer;

    @ManyToOne
    private Goods product;

    private Integer quantity;

    public CartItem() {}

    public CartItem(Buyer buyer, Goods product, Integer quantity) {
        this.buyer = buyer;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }
    public Buyer getBuyer() {
        return buyer;
    }
    public void setBuyer(Buyer buyer) {
        this.buyer = buyer;
    }
    public Goods getProduct() {
        return product;
    }
    public void setProduct(Goods product) {
        this.product = product;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
