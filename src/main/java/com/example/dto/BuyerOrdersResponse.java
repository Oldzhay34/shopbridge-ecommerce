package com.example.dto;

import java.util.List;

public class BuyerOrdersResponse {
    private boolean success = true;
    private List<BuyerOrderDetail> details;

    public BuyerOrdersResponse() {}

    public BuyerOrdersResponse(List<BuyerOrderDetail> details) {
        this.details = details;
    }

    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public List<BuyerOrderDetail> getDetails() {
        return details;
    }
    public void setDetails(List<BuyerOrderDetail> details) {
        this.details = details;
    }

    public static class BuyerOrderDetail {
        private Long orderId;
        private String company;
        private String estimatedDelivery;
        private String orderStatus;
        private String address;
        private List<BuyerOrderProduct> products;

        public BuyerOrderDetail() {}

        public Long getOrderId() {
            return orderId;
        }
        public void setOrderId(Long orderId) {
            this.orderId = orderId;
        }
        public String getCompany() {
            return company;
        }
        public void setCompany(String company) {
            this.company = company;
        }
        public String getEstimatedDelivery() {
            return estimatedDelivery;
        }
        public void setEstimatedDelivery(String estimatedDelivery) {
            this.estimatedDelivery = estimatedDelivery;
        }
        public String getOrderStatus() {
            return orderStatus;
        }
        public void setOrderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
        }
        public String getAddress() {
            return address;
        }
        public void setAddress(String address) {
            this.address = address;
        }
        public List<BuyerOrderProduct> getProducts() {
            return products;
        }
        public void setProducts(List<BuyerOrderProduct> products) {
            this.products = products;
        }
    }

    public static class BuyerOrderProduct {
        private String name;
        private String picture;
        private Integer quantity;

        public BuyerOrderProduct() {}

        public BuyerOrderProduct(String name, String picture, Integer quantity) {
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
}
