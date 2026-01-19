package com.example.repository;

import com.example.model.OrderProduct;
import com.example.model.OrderProductId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderProductRepository
        extends JpaRepository<OrderProduct, OrderProductId> {

    List<OrderProduct> findByOrder_Id(Long orderId);

    long countByProduct_Id(Long id);
}
