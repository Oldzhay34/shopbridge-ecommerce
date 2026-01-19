package com.example.controller;

import com.example.dto.AdminReturnDto;
import com.example.model.Return;
import com.example.service.ReturnService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/returns")
@CrossOrigin("*")
public class AdminAllReturnController {

    private final ReturnService returnService;

    public AdminAllReturnController(ReturnService returnService) {
        this.returnService = returnService;
    }

    @GetMapping
    public List<AdminReturnDto> allReturns() {
        return returnService.getAllReturnsForAdmin();
    }

    @PutMapping("/{id}/status")
    public void updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        returnService.updateReturnStatus(id, status);
    }
}
