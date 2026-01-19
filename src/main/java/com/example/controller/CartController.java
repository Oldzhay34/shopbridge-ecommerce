package com.example.controller;

import com.example.dto.CartProductDto;
import com.example.dto.CartResponse;
import com.example.dto.CheckoutRequest;
import com.example.model.CartItem;
import com.example.service.BuyerOrderService;
import com.example.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {

    private final CartService service;
    private final BuyerOrderService orderService; // Sipariş için eklendi

    public CartController(CartService s, BuyerOrderService o) {
        this.service = s;
        this.orderService = o;
    }

    @PostMapping("/add")
    public CartItem addToCart(@RequestBody Map<String, Long> req) {
        return service.addToCart(req.get("userId"), req.get("productId"));
    }

    @GetMapping("/{buyerId}")
    public List<CartItem> getCart(@PathVariable Long buyerId) {
        return service.getCart(buyerId);
    }

    @PutMapping("/inc")
    public CartItem inc(@RequestBody Map<String, Long> req) {
        return service.increaseQuantity(req.get("userId"), req.get("productId"));
    }

    @PutMapping("/dec")
    public CartItem dec(@RequestBody Map<String, Long> req) {
        return service.decreaseQuantity(req.get("userId"), req.get("productId"));
    }

    @DeleteMapping("/remove")
    public void remove(@RequestBody Map<String, Long> req) {
        service.removeFromCart(req.get("userId"), req.get("productId"));
    }

    @GetMapping("/total/{buyerId}")
    public double total(@PathVariable Long buyerId) {
        return service.calculateTotal(buyerId);
    }

    @PostMapping("/checkout/{buyerId}")
    public ResponseEntity<String> checkout(
            @PathVariable Long buyerId,
            @RequestBody CheckoutRequest req
    ) {
        if (buyerId == null) {
            return ResponseEntity.badRequest().body("BuyerId is null");
        }
        if (req.getAddressId() == null) {
            return ResponseEntity.badRequest().body("AddressId is null");
        }
        orderService.createOrderFromCart(buyerId, req.getAddressId());
        return ResponseEntity.ok("Order created successfully!");
    }

    @GetMapping("/load/{buyerId}")
    public CartResponse loadCart(@PathVariable Long buyerId) {

        List<CartItem> items = service.getCart(buyerId);

        List<CartProductDto> products = items.stream().map(item -> {
            CartProductDto dto = new CartProductDto();
            dto.setProductId(item.getProduct().getId());
            dto.setName(item.getProduct().getName());
            dto.setDescription(item.getProduct().getDescription());
            dto.setPicture(item.getProduct().getPicture());
            dto.setPrice(item.getProduct().getPrice());
            dto.setQuantity(item.getQuantity());
            return dto;
        }).toList();

        double total = service.calculateTotal(buyerId);

        return new CartResponse(products, total);
    }
}
