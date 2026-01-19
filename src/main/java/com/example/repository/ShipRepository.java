package com.example.repository;

import com.example.model.Ship;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShipRepository extends JpaRepository<Ship, Long> {

    Optional<Ship> findFirstByOrder_Id(Long orderId);

    boolean existsByOrder_Id(Long orderId);
}
