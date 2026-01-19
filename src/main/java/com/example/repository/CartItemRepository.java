package com.example.repository;

import com.example.model.CartItem;
import com.example.model.Buyer;
import com.example.model.Goods;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByBuyer(Buyer buyer);
    Optional<CartItem> findByBuyerAndProduct(Buyer buyer, Goods product);
    @Transactional
    void deleteByBuyerAndProduct(Buyer buyer, Goods product);
    List<CartItem> findByBuyer_Id(Long buyerId);
}
