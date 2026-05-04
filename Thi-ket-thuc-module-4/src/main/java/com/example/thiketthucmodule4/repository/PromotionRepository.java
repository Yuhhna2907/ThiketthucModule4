package com.example.thiketthucmodule4.repository;

import com.example.thiketthucmodule4.model.Promotion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    @Query("SELECT p FROM Promotion p WHERE " +
           "(:discountAmount IS NULL OR p.discountAmount = :discountAmount) AND " +
           "(:startDate IS NULL OR p.startDate = :startDate) AND " +
           "(:endDate IS NULL OR p.endDate = :endDate)")
    Page<Promotion> searchPromotions(@Param("discountAmount") BigDecimal discountAmount,
                                     @Param("startDate") LocalDate startDate,
                                     @Param("endDate") LocalDate endDate,
                                     Pageable pageable);
}
