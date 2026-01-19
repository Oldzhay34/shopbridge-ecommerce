package com.example.repository;

import com.example.enums.StoreSituation;
import com.example.model.Goods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface GoodsRepository extends JpaRepository<Goods, Long> {

    List<Goods> findByNameContainingIgnoreCase(String keyword);


    @Query("select distinct g.category from Goods g where g.category is not null")
    List<String> findAllCategories();


    List<Goods> findByCategory(String category);

    List<Goods> findByPriceBetween(Double min, Double max);

    List<Goods> findByCategoryAndPriceBetween(
            String category,
            Double min,
            Double max
    );
    List<Goods> findByStoreSituation(StoreSituation situation);

    List<Goods> findByStoreSituationAndNameContainingIgnoreCase(
            StoreSituation situation, String keyword
    );

    List<Goods> findByStoreSituationAndPriceBetween(
            StoreSituation situation, Double min, Double max
    );

    List<Goods> findByStoreSituationAndCategoryAndPriceBetween(
            StoreSituation situation, String category, Double min, Double max
    );

    @Query("select distinct g.category from Goods g where g.storeSituation = 'ACTIVE'")
    List<String> findAllActiveCategories();

}
