package com.example.dto;

import java.util.List;

public class AdminOrderDto {

    private Long orderId;
    private String status;
    private String deliveryStatus;
    private String courierCompany;
    private String estimatedDelivery;
    private String address;
    private String buyerName;
    private List<AdminOrderProductDto> products;

    public AdminOrderDto() {}

    public Long getOrderId() {
        return orderId;
    }
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }
    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public String getCourierCompany() {
        return courierCompany;
    }
    public void setCourierCompany(String courierCompany) {
        this.courierCompany = courierCompany;
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery;
    }
    public void setEstimatedDelivery(String estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getBuyerName() {
        return buyerName;
    }
    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public List<AdminOrderProductDto> getProducts() {
        return products;
    }
    public void setProducts(List<AdminOrderProductDto> products) {
        this.products = products;
    }
}
