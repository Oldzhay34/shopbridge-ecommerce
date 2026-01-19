package com.example.controller;

import com.example.dto.OrderSummaryDto;
import com.example.dto.ReturnReasonRequest;
import com.example.model.Return;
import com.example.service.BuyerOrderService;
import com.example.service.ReturnService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/returns")
public class ReturnController {

    private final ReturnService returnService;

    public ReturnController(ReturnService returnService) {
        this.returnService = returnService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createReturn(
            @RequestBody ReturnReasonRequest request
    ) {
        try {
            return ResponseEntity.ok(
                    returnService.createReturn(request)
            );
        } catch (RuntimeException ex) {
            return ResponseEntity
                    .badRequest()
                    .body(ex.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Return>> getAllReturns() {
        return ResponseEntity.ok(returnService.getAllReturns());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Return> getReturnById(@PathVariable Long id) {
        return ResponseEntity.ok(returnService.getReturnById(id));
    }

    @PostMapping
    public ResponseEntity<Return> createReturn(@RequestBody Return returnRequest) {
        return ResponseEntity.ok(returnService.createReturn(returnRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Return> updateReturnReason(
            @PathVariable Long id,
            @RequestParam String reason
    ) {
        return ResponseEntity.ok(
                returnService.updateReturnReason(id, reason)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReturn(@PathVariable Long id) {
        returnService.deleteReturn(id);
        return ResponseEntity.noContent().build();
    }

}
