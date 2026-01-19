package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "index"; // login içinde
    }

    @GetMapping("/filter")
    public String filter() {
        return "filter";
    }

    @GetMapping("/orders")
    public String ordersPage() {
        return "orders";
    }

    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }
    @GetMapping("/return")
    public String returnPage() {
        return "return";
    }
    @GetMapping("/product/{id}")
    public String productPage(@PathVariable Long id) {
        return "product";
    }

    @GetMapping("/adminProducts")
    public String adminProducts() {
        return "adminProducts";
    }

    @GetMapping("/addProduct")
    public String addProduct() {
        return "addProduct";
    }

    @GetMapping("/allOrders")
    public String allOrders() {
        return "allOrders";
    }

    @GetMapping("/allReturns")
    public String allReturns() {
        return "allReturns";
    }
    @GetMapping("/addAddress")
    public String addAddress() {
        return "addAddress";
    }
    @GetMapping("/buy")
    public String buy() {
        return "buy";
    }


}
