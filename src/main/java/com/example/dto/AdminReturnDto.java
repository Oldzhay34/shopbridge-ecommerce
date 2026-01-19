package com.example.dto;

public class AdminReturnDto {

    private Long id;
    private String buyerName;
    private String buyerEmail;

    private Long orderId;

    private String productName;
    private String productPicture;

    private String reason;
    private String status;

    public void setId(Long id) {
        this.id = id;
    }

    public void setBuyerName(String name) {
        this.buyerName = name;
    }

    public void setBuyerEmail(String email) {
        this.buyerEmail = email;
    }

    public void setOrderId(Long id) {
        this.orderId = id;
    }

    public void setProductName(String name) {
        this.productName = name;
    }

    public void setProductPicture(String picture) {
        this.productPicture = picture;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public Long getId() { return id; }
    public String getBuyerName() { return buyerName; }
    public String getBuyerEmail() { return buyerEmail; }
    public Long getOrderId() { return orderId; }
    public String getProductName() { return productName; }
    public String getProductPicture() { return productPicture; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }

}
