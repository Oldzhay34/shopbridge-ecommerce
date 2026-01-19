package com.example.service;

import com.example.dto.OrderSummaryDto;
import com.example.model.*;
import com.example.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuyerOrderService {

    private final ShipRepository shipRepository;
    private final BuyerRepository buyerRepository;
    private final GoodsRepository goodsRepository;
    private final AddressRepository addressRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final OrderProductRepository orderProductRepository;
    private final ReturnRepository returnRepository;

    @Autowired
    public BuyerOrderService(
            ShipRepository shipRepository,
            BuyerRepository buyerRepository,
            GoodsRepository goodsRepository,
            AddressRepository addressRepository,
            CartItemRepository cartItemRepository,
            OrderRepository orderRepository,
            OrderProductRepository orderProductRepository,
            ReturnRepository returnRepository // 🔥 EKLENDİ
    ) {
        this.shipRepository = shipRepository;
        this.buyerRepository = buyerRepository;
        this.goodsRepository = goodsRepository;
        this.addressRepository = addressRepository;
        this.cartItemRepository = cartItemRepository;
        this.orderRepository = orderRepository;
        this.orderProductRepository = orderProductRepository;
        this.returnRepository = returnRepository; // 🔥 EKLENDİ
    }


    @Transactional
    public Ship createOrder(Long buyerId, Long goodsId) {

        Buyer buyer = buyerRepository.findById(buyerId)
                .orElseThrow(() -> new IllegalArgumentException("Buyer not found"));

        Goods goods = goodsRepository.findById(goodsId)
                .orElseThrow(() -> new IllegalArgumentException("Goods not found"));


        Order order = new Order();
        order.setBuyer(buyer);
        order.setStatus("CREATED");
        order.setTotalPrice(goods.getPrice());

        orderRepository.save(order);


        OrderProduct op = new OrderProduct();
        op.setOrder(order);
        op.setProduct(goods);
        op.setQuantity(1);
        op.setPrice(goods.getPrice());

        orderProductRepository.save(op);


        Ship ship = new Ship();
        ship.setOrder(order);
        ship.setBuyer(buyer);
        ship.setCourierCompany("DHL-Home Global");
        ship.setEstimatedDelivery("3-5 days");
        ship.setDeliveryStatus("PREPARING");

        return shipRepository.save(ship);
    }


    public List<Ship> getAllOrders() {
        return shipRepository.findAll();
    }

    public Ship getOrderByOrderId(Long orderId) {
        return shipRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }

    public Ship updateOrderStatus(Long orderId, String newStatus) {
        Ship ship = shipRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        ship.setDeliveryStatus(newStatus);
        return shipRepository.save(ship);
    }

    @Transactional
    public void createOrderFromCart(Long buyerId, Long addressId) {

        Buyer buyer = buyerRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        List<CartItem> cartItems = cartItemRepository.findByBuyer(buyer);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setBuyer(buyer);
        order.setAddress(address);
        order.setStatus("CREATED");
        order.setTotalPrice(0.0);

        orderRepository.save(order);

        double total = 0;

        for (CartItem item : cartItems) {
            OrderProduct op = new OrderProduct();
            op.setOrder(order);
            op.setProduct(item.getProduct());
            op.setQuantity(item.getQuantity());
            op.setPrice(item.getProduct().getPrice());

            total += item.getProduct().getPrice() * item.getQuantity();
            orderProductRepository.save(op);
        }

        order.setTotalPrice(total);
        orderRepository.save(order);

        cartItemRepository.deleteAll(cartItems);
    }

    public List<Order> getOrdersByBuyer(Long buyerId) {
        Buyer buyer = buyerRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        return orderRepository.findByBuyer(buyer);
    }


    public List<OrderSummaryDto> getOrdersWithReturnInfo(Long buyerId) {

        Buyer buyer = buyerRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        return orderRepository.findByBuyer(buyer).stream()
                .map(o -> new OrderSummaryDto(
                        o.getId(),
                        o.getStatus(),
                        o.getTotalPrice(),
                        returnRepository.existsByOrderId(o.getId())
                ))
                .toList();
    }
}
