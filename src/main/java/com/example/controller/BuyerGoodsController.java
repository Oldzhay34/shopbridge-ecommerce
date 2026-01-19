package com.example.controller;

import com.example.enums.StoreSituation;
import com.example.model.Goods;
import com.example.repository.GoodsRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buyer/goods")
public class BuyerGoodsController {

    private final GoodsRepository goodsRepository;

    public BuyerGoodsController(GoodsRepository goodsRepository) {
        this.goodsRepository = goodsRepository;
    }

    @GetMapping
    public ResponseEntity<List<Goods>> getAllGoods() {
        return ResponseEntity.ok(
                goodsRepository.findByStoreSituation(StoreSituation.ACTIVE)
        );
    }

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(
                goodsRepository.findAllActiveCategories()
        );
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Goods>> filterGoods(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max,
            @RequestParam(required = false) String sort
    ) {
        double minVal = min != null ? min : 0;
        double maxVal = max != null ? max : Double.MAX_VALUE;

        List<Goods> result;

        if (category != null && !category.isEmpty()) {
            result = goodsRepository.findByStoreSituationAndCategoryAndPriceBetween(
                    StoreSituation.ACTIVE, category, minVal, maxVal
            );
        } else {
            result = goodsRepository.findByStoreSituationAndPriceBetween(
                    StoreSituation.ACTIVE, minVal, maxVal
            );
        }


        if (sort != null && !sort.isBlank()) {
            switch (sort) {
                case "asc" -> result.sort((a, b) -> a.getPrice().compareTo(b.getPrice()));
                case "desc" -> result.sort((a, b) -> b.getPrice().compareTo(a.getPrice()));
            }
        }

        return ResponseEntity.ok(result);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Goods> getGoodsById(@PathVariable Long id) {
        return goodsRepository.findById(id)
                .filter(g -> g.getStoreSituation() == StoreSituation.ACTIVE)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

