package com.example.controller;

import com.example.dto.LoginRequest;
import com.example.dto.LoginResponse;
import com.example.dto.UpdateProfileRequest;
import com.example.model.Buyer;
import com.example.service.BuyerAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buyer/account")
public class BuyerAccountController {

    @Autowired
    private BuyerAccountService buyerAccountService;

    @PostMapping("/register")
    public ResponseEntity<Buyer> registerBuyer(@RequestBody Buyer buyer) {
        Buyer newBuyer = buyerAccountService.registerBuyer(buyer);
        return ResponseEntity.ok(newBuyer);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        System.out.println(">>> LOGIN ENDPOINT CALISTI <<<");
        System.out.println("EMAIL = " + request.email());
        System.out.println("PASSWORD = " + request.password());

        Buyer buyer = buyerAccountService.login(
                request.email(),
                request.password()
        );

        return ResponseEntity.ok(
                new LoginResponse(
                        buyer.getId(),
                        buyer.getName(),
                        buyer.getEmail(),
                        buyer.getRole()
                )
        );
    }


    @GetMapping
    public ResponseEntity<List<Buyer>> getAllBuyers() {
        return ResponseEntity.ok(buyerAccountService.getAllBuyers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Buyer> getBuyerById(@PathVariable Long id) {
        return ResponseEntity.ok(buyerAccountService.getBuyerById(id));
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<Buyer> updateBuyer(@PathVariable Long id, @RequestBody Buyer updatedBuyer) {
        return ResponseEntity.ok(buyerAccountService.updateAccountDetails(id, updatedBuyer));
    }

    @PutMapping("/{id}/password")
    public ResponseEntity<Buyer> updatePassword(@PathVariable Long id, @RequestParam String newPassword) {
        return ResponseEntity.ok(buyerAccountService.updatePassword(id, newPassword));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuyer(@PathVariable Long id) {
        buyerAccountService.deleteBuyer(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/profile")
    public ResponseEntity<Buyer> updateProfile(
            @RequestBody UpdateProfileRequest request
    ) {
        return ResponseEntity.ok(
                buyerAccountService.updateProfile(request)
        );
    }
    @GetMapping("/{id}/profile")
    public ResponseEntity<Buyer> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(
                buyerAccountService.getBuyerById(id)
        );
    }


}
