package com.example.repository;

import com.example.model.Return;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReturnRepository extends JpaRepository<Return, Long> {
    List<Return> findByBuyer_Id(Long buyerId);
    boolean existsByOrderId(Long orderId);
    @Query("""
    select distinct r
    from Return r
    join fetch r.order o
    join fetch r.buyer b
    join fetch o.orderProducts op
    join fetch op.product
""")
    List<Return> findAllWithOrderProducts();
}