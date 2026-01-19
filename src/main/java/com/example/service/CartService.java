package com.example.service;

import com.example.model.CartItem;
import com.example.model.Buyer;
import com.example.model.Goods;
import com.example.repository.CartItemRepository;
import com.example.repository.BuyerRepository;
import com.example.repository.GoodsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartRepo;
    private final BuyerRepository buyerRepo;
    private final GoodsRepository goodsRepo;

    public CartService(CartItemRepository c, BuyerRepository b, GoodsRepository g) {
        this.cartRepo = c;
        this.buyerRepo = b;
        this.goodsRepo = g;
    }

    public CartItem addToCart(Long buyerId, Long productId) {

        Buyer buyer = buyerRepo.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Goods product = goodsRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));


        return cartRepo.findByBuyerAndProduct(buyer, product)
                .map(item -> {
                    item.setQuantity(item.getQuantity() + 1);
                    return cartRepo.save(item);
                })
                .orElseGet(() -> cartRepo.save(new CartItem(buyer, product, 1)));
    }

    public List<CartItem> getCart(Long buyerId) {
        Buyer buyer = buyerRepo.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        return cartRepo.findByBuyer(buyer);
    }

    public void removeFromCart(Long buyerId, Long productId) {
        Buyer buyer = buyerRepo.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Goods product = goodsRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        cartRepo.deleteByBuyerAndProduct(buyer, product);
    }
    public CartItem increaseQuantity(Long buyerId, Long productId) {
        return changeQuantity(buyerId, productId, +1);
    }

    public CartItem decreaseQuantity(Long buyerId, Long productId) {
        return changeQuantity(buyerId, productId, -1);
    }

    private CartItem changeQuantity(Long buyerId, Long productId, int diff) {
        Buyer buyer = buyerRepo.findById(buyerId).orElseThrow();
        Goods product = goodsRepo.findById(productId).orElseThrow();
        CartItem item = cartRepo.findByBuyerAndProduct(buyer, product)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        int newQty = item.getQuantity() + diff;
        if (newQty <= 0) {
            cartRepo.delete(item);
            return null;
        }

        item.setQuantity(newQty);
        return cartRepo.save(item);
    }

    public double calculateTotal(Long buyerId) {
        return getCart(buyerId).stream()
                .mapToDouble(c -> c.getProduct().getPrice() * c.getQuantity())
                .sum();
    }

    public void clearCart(Long buyerId) {
        Buyer buyer = buyerRepo.findById(buyerId).orElseThrow();
        cartRepo.deleteAll(cartRepo.findByBuyer(buyer));
    }

}
