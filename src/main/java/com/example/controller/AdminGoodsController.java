package com.example.controller;

import com.example.model.Goods;
import com.example.service.GoodsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
@CrossOrigin("*")
public class AdminGoodsController {

    private final GoodsService goodsService;

    public AdminGoodsController(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    @GetMapping
    public ResponseEntity<List<Goods>> getAll() {
        return ResponseEntity.ok(goodsService.getAllGoods());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goods> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(goodsService.getGoodsById(id));
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Goods> add(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String category,
            @RequestParam Double price,
            @RequestParam Integer stock,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        return ResponseEntity.ok(
                goodsService.addGoodsWithImage(name, description, category, price, stock, image)
        );
    }


    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<Goods> update(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String category,
            @RequestParam Double price,
            @RequestParam Integer stock,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        return ResponseEntity.ok(
                goodsService.updateGoodsWithImage(id, name, description, category, price, stock, image)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            goodsService.deleteGoods(id);
            return ResponseEntity.ok().build();
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
        }
    }
}
