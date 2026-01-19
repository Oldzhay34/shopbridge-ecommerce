package com.example.service;

import com.example.model.Order;
import org.springframework.stereotype.Service;

@Service
public class PayPalPayment implements PaymentServiceInterface{
    @Override
    public void pay(Order order) {
        System.out.println("Paid with PayPal for order: " + order.getId());
    }
}
