package com.example.service;

import com.example.dto.AdminOrderDto;
import com.example.dto.AdminOrderProductDto;
import com.example.model.Address;
import com.example.model.Order;
import com.example.repository.OrderRepository;
import com.example.repository.ShipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminOrderService {

    private final OrderRepository orderRepository;
    private final ShipRepository shipRepository;

    public AdminOrderService(OrderRepository orderRepository, ShipRepository shipRepository) {
        this.orderRepository = orderRepository;
        this.shipRepository = shipRepository;
    }

    public List<AdminOrderDto> getAllOrders() {

        return orderRepository.findAll().stream().map(order -> {

            AdminOrderDto dto = new AdminOrderDto();
            dto.setOrderId(order.getId());
            dto.setStatus(order.getStatus());
            dto.setBuyerName(order.getBuyer().getName());

            Address a = order.getAddress();
            if (a != null) {
                dto.setAddress(a.getProvince() + " / " + a.getDistrict() + " / " + a.getStreet());
            }

            dto.setProducts(
                    order.getOrderProducts().stream()
                            .map(op -> new AdminOrderProductDto(op.getProduct().getName(), op.getProduct().getPicture(), op.getQuantity())).toList()
            );
            shipRepository.findFirstByOrder_Id(order.getId())
                    .ifPresent(ship -> {dto.setDeliveryStatus(ship.getDeliveryStatus());dto.setCourierCompany(ship.getCourierCompany());dto.setEstimatedDelivery(ship.getEstimatedDelivery());});

            return dto;
        }).toList();
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
