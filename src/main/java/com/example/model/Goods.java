package com.example.model;

import com.example.enums.StoreSituation;
import jakarta.persistence.*;

@Entity
@Table(name = "goods")
public class Goods {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String category;

    @Column(name = "picture")
    private String picture;

    private Double price;
    private Integer stock;


    @Enumerated(EnumType.STRING)
    @Column(name = "store_situation")
    private StoreSituation storeSituation = StoreSituation.ACTIVE;


    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPicture() { return picture; }
    public void setPicture(String picture) { this.picture = picture; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public StoreSituation getStoreSituation() {
        return storeSituation;
    }

    public void setStoreSituation(StoreSituation storeSituation) {
        this.storeSituation = storeSituation;
    }
}

