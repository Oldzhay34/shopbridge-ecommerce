package com.example.controller;

import com.example.model.Ship;
import com.example.service.ShippingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ship")
public class ShipController {

    private final ShippingService shipService;

    public ShipController(ShippingService shipService) {
        this.shipService = shipService;
    }

    @PutMapping("/updateStatus/{orderId}")
    public ResponseEntity<Ship> updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status
    ) {
        return ResponseEntity.ok(
                shipService.updateDeliveryStatus(orderId, status)
        );
    }

    @PostMapping("/create/{orderId}")
    public ResponseEntity<Ship> createIfNotExists(
            @PathVariable Long orderId,
            @RequestParam String status
    ) {
        return ResponseEntity.ok(
                shipService.createShipmentIfNotExists(orderId, status)
        );
    }
}
