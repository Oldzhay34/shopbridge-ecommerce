package com.example.service;

import com.example.model.Order;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements PaymentServiceInterface {
    @Override
    public void pay(Order order) {
        System.out.println("Paid with credit card for order: " + order.getId());
    }
}
