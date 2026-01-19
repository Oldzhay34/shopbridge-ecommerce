package com.example.dto;

public class CreateOrderRequest {

    private Long buyerId;

    private String country;
    private String province;
    private String district;
    private String neighborhood;
    private String street;
    private int houseNumber;
    private int apartmentNumber;

    public Long getBuyerId() {
        return buyerId;
    }

    public String getCountry() {
        return country;
    }

    public String getProvince() {
        return province;
    }

    public String getDistrict() {
        return district;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getStreet() {
        return street;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public int getApartmentNumber() {
        return apartmentNumber;
    }

}
