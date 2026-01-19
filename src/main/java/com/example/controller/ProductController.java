package com.example.controller;

import com.example.model.Goods;
import com.example.service.GoodsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final GoodsService goodsService;

    public ProductController(GoodsService goodsService) {
        this.goodsService = goodsService;
    }

    @GetMapping("/filter")
    public List<Goods> filter(
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String category
    ) {
        return goodsService.filterGoods(sort, minPrice, maxPrice, category);
    }

    @GetMapping("/categories")
    public List<String> categories() {
        return goodsService.getAllCategories();
    }
    @GetMapping("/{id}")
    public Goods getProductById(@PathVariable Long id) {
        return goodsService.getGoodsById(id);
    }


}

