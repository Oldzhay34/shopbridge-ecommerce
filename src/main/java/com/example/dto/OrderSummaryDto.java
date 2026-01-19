package com.example.dto;

public record OrderSummaryDto(
        Long id,
        String status,
        Double totalPrice,
        boolean hasReturn
) {}
