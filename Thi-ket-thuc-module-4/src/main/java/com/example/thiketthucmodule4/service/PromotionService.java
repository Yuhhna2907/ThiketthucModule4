package com.example.thiketthucmodule4.service;

import com.example.thiketthucmodule4.model.Promotion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public interface PromotionService {
    Page<Promotion> findAll(Pageable pageable);
    Optional<Promotion> findById(Long id);
    Promotion save(Promotion promotion);
    void deleteById(Long id);
    Page<Promotion> searchPromotions(BigDecimal discountAmount, LocalDate startDate, LocalDate endDate, Pageable pageable);
}
