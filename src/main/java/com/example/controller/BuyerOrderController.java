package com.example.controller;

import com.example.dto.OrderSummaryDto;
import com.example.model.Order;
import com.example.model.Ship;
import com.example.service.BuyerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buyer/order")
public class BuyerOrderController {

    @Autowired
    private BuyerOrderService buyerOrderService;

    @PostMapping("/create")
    public ResponseEntity<Ship> createOrder(@RequestParam Long buyerId, @RequestParam Long goodsId) {
        Ship order = buyerOrderService.createOrder(buyerId, goodsId);
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Ship>> getAllOrders() {
        return ResponseEntity.ok(buyerOrderService.getAllOrders());
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Ship> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(buyerOrderService.getOrderByOrderId(orderId));
    }

    @PutMapping("/{orderId}/status")
    public ResponseEntity<Ship> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam String newStatus) {
        return ResponseEntity.ok(buyerOrderService.updateOrderStatus(orderId, newStatus));
    }
    @GetMapping("/buyer/{buyerId}")
    public ResponseEntity<List<Order>> getOrdersByBuyer(
            @PathVariable Long buyerId) {

        return ResponseEntity.ok(
                buyerOrderService.getOrdersByBuyer(buyerId)
        );
    }
    @GetMapping("/buyer/{buyerId}/summary")
    public ResponseEntity<List<OrderSummaryDto>> getOrdersSummary(
            @PathVariable Long buyerId
    ) {
        return ResponseEntity.ok(
                buyerOrderService.getOrdersWithReturnInfo(buyerId)
        );
    }

}
