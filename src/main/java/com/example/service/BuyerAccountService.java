package com.example.service;

import com.example.dto.UpdateProfileRequest;
import com.example.model.Buyer;
import com.example.repository.BuyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerAccountService {

    @Autowired
    private BuyerRepository buyerRepository;

    // Yeni hesap oluşturma
    public Buyer registerBuyer(Buyer buyer) {
        buyer.setRole("buyer");

        return buyerRepository.save(buyer);
    }

    public Buyer login(String email, String password) {

        System.out.println("SERVICE LOGIN email=" + email + " password=" + password);

        Buyer buyer = buyerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("DB PASSWORD = " + buyer.getPassword());

        if (!buyer.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return buyer;
    }
    // Tüm kullanıcıları listele
    public List<Buyer> getAllBuyers() {
        return buyerRepository.findAll();
    }


    public Buyer getBuyerById(Long id) {
        return buyerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Buyer not found"));
    }


    public Buyer updatePassword(Long id, String newPassword) {
        Buyer buyer = getBuyerById(id);
        buyer.setPassword(newPassword);
        return buyerRepository.save(buyer);
    }

    // E-posta veya kullanıcı adı değiştirme
    public Buyer updateAccountDetails(Long id, Buyer updatedBuyer) {
        Buyer existing = getBuyerById(id);
        existing.setName(updatedBuyer.getName());
        existing.setEmail(updatedBuyer.getEmail());
        return buyerRepository.save(existing);
    }

    // Hesap silme
    public void deleteBuyer(Long id) {
        buyerRepository.deleteById(id);
    }

    public Buyer updateProfile(UpdateProfileRequest req) {

        Buyer buyer = buyerRepository.findById(req.getUserId())
                .orElseThrow(() -> new RuntimeException("Buyer not found"));


        buyer.setName(req.getFullName());
        buyer.setBirthday(req.getBirthday());
        buyer.setSex(req.getSex());

        return buyerRepository.save(buyer);
    }


}
