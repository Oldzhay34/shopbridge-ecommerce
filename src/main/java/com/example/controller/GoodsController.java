package com.example.controller;

import com.example.model.Goods;
import com.example.service.GoodsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goods")
@CrossOrigin("*")
public class GoodsController {

    private final GoodsService goodsService;

    public GoodsController(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    /* =========================
       BUYER → TÜM ÜRÜNLER
       ========================= */
    @GetMapping
    public ResponseEntity<List<Goods>> getAllGoods() {
        return ResponseEntity.ok(goodsService.getAllGoods());
    }

    /* =========================
       BUYER → ÜRÜN DETAY
       ========================= */
    @GetMapping("/{id}")
    public ResponseEntity<Goods> getGoodsById(@PathVariable Long id) {
        return ResponseEntity.ok(goodsService.getGoodsById(id));
    }

    /* =========================
       BUYER → ARAMA
       ========================= */
    @GetMapping("/search")
    public ResponseEntity<List<Goods>> searchGoods(
            @RequestParam String keyword
    ) {
        return ResponseEntity.ok(goodsService.searchGoods(keyword));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Goods>> filterGoods(
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String category
    ) {
        return ResponseEntity.ok(
                goodsService.filterGoods(sort, minPrice, maxPrice, category)
        );
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        return ResponseEntity.ok(goodsService.getAllCategories());
    }
}
