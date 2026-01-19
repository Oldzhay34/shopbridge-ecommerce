package com.example.service;

import com.example.model.Order;
import com.example.model.Ship;
import com.example.repository.OrderRepository;
import com.example.repository.ShipRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private final ShipRepository shipRepository;
    private final OrderRepository orderRepository;

    public ShippingService(
            ShipRepository shipRepository,
            OrderRepository orderRepository
    ) {
        this.shipRepository = shipRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Ship updateDeliveryStatus(Long orderId, String status) {

        Ship ship = shipRepository.findFirstByOrder_Id(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Shipping not found"));

        ship.setDeliveryStatus(status);
        return ship;
    }

    @Transactional
    public Ship createShipmentIfNotExists(Long orderId, String status) {

        if (shipRepository.existsByOrder_Id(orderId)) {
            return shipRepository.findFirstByOrder_Id(orderId).get();
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Ship ship = new Ship();
        ship.setOrder(order);
        ship.setBuyer(order.getBuyer());

        ship.setDeliveryStatus(status);

        // 🔥 STATIC DEĞERLER (DB’YE KAYIT)
        ship.setCourierCompany("DHL-Home Global");
        ship.setEstimatedDelivery("3-5 days");

        return shipRepository.save(ship);
    }
}
