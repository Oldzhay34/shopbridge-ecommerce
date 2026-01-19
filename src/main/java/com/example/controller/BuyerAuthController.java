package com.example.controller;

import com.example.model.Buyer;
import com.example.repository.BuyerRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buyer")
@CrossOrigin(origins = "*")
public class BuyerAuthController {

    private final BuyerRepository buyerRepository;

    public BuyerAuthController(BuyerRepository buyerRepository) {
        this.buyerRepository = buyerRepository;
    }

    @PostMapping("/register")
    public Buyer register(@RequestBody Buyer buyer) {
        buyer.setRole("buyer");
        return buyerRepository.save(buyer);
    }

    @GetMapping("/login")
    public Buyer login(@RequestParam String email,
                       @RequestParam String password) {

        return buyerRepository.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }
}
