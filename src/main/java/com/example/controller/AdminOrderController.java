package com.example.controller;

import com.example.dto.AdminOrderDto;
import com.example.model.Order;
import com.example.service.AdminOrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
@CrossOrigin("*")
public class AdminOrderController {

    private final AdminOrderService adminOrderService;

    public AdminOrderController(AdminOrderService service) {
        this.adminOrderService = service;
    }

    @GetMapping
    public List<AdminOrderDto> getAllOrders() {
        return adminOrderService.getAllOrders();
    }

    @PutMapping("/status/{orderId}")
    public Order updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        return adminOrderService.updateOrderStatus(orderId, status);
    }
}
