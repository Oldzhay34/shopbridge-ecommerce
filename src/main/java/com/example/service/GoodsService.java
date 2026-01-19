package com.example.service;

import com.example.enums.StoreSituation;
import com.example.model.Goods;
import com.example.repository.GoodsRepository;
import com.example.repository.OrderProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class GoodsService {

    private final GoodsRepository goodsRepository;
    private final OrderProductRepository orderProductRepository;

    public GoodsService(GoodsRepository goodsRepository,
                        OrderProductRepository orderProductRepository) {
        this.goodsRepository = goodsRepository;
        this.orderProductRepository = orderProductRepository;
    }

    public List<Goods> getAllGoods() {
        return goodsRepository.findAll();
    }

    public Goods getGoodsById(Long id) {
        return goodsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Goods not found with ID: " + id));
    }

    public List<Goods> searchGoods(String keyword) {
        return goodsRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Goods> filterGoods(
            String sort,
            Double minPrice,
            Double maxPrice,
            String category
    ) {

        double min = (minPrice != null) ? minPrice : 0;
        double max = (maxPrice != null) ? maxPrice : Double.MAX_VALUE;

        List<Goods> result;

        if (category != null && !category.isEmpty()) {
            result = goodsRepository
                    .findByCategoryAndPriceBetween(category, min, max);
        } else {
            result = goodsRepository
                    .findByPriceBetween(min, max);
        }


        if (sort != null) {
            switch (sort) {
                case "asc" ->
                        result.sort((a, b) -> a.getPrice().compareTo(b.getPrice()));
                case "desc" ->
                        result.sort((a, b) -> b.getPrice().compareTo(a.getPrice()));
            }
        }

        return result;
    }

    public List<String> getAllCategories() {
        return goodsRepository.findAllCategories();
    }

    public Goods addGoodsWithImage(
            String name,
            String description,
            String category,
            Double price,
            Integer stock,
            MultipartFile image
    ) {

        Goods g = new Goods();
        g.setName(name);
        g.setDescription(description);
        g.setCategory(category);
        g.setPrice(price);
        g.setStock(stock);

        if (image != null && !image.isEmpty()) {
            g.setPicture(saveImage(image));
        }

        return goodsRepository.save(g);
    }

    public Goods updateGoodsWithImage(
            Long id,
            String name,
            String description,
            String category,
            Double price,
            Integer stock,
            MultipartFile image
    ) {

        Goods existing = getGoodsById(id);

        existing.setName(name);
        existing.setDescription(description);
        existing.setCategory(category);
        existing.setPrice(price);
        existing.setStock(stock);

        if (image != null && !image.isEmpty()) {
            existing.setPicture(saveImage(image));
        }

        return goodsRepository.save(existing);
    }

    public void deleteGoods(Long id) {

        Goods goods = getGoodsById(id);

        long usedCount = orderProductRepository.countByProduct_Id(id);

        if (usedCount > 0) {

            goods.setStoreSituation(StoreSituation.PASSIVE);
            goodsRepository.save(goods);
            return;
        }


        goodsRepository.delete(goods);
    }

    private String saveImage(MultipartFile file) {
        try {
            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(file.getInputStream(), uploadPath.resolve(filename));
            return filename;

        } catch (Exception e) {
            throw new RuntimeException("Image upload failed: " + e.getMessage());
        }
    }
}
