package com.example.thiketthucmodule4.service;

import com.example.thiketthucmodule4.model.Promotion;
import com.example.thiketthucmodule4.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PromotionServiceImpl implements PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    @Override
    public Page<Promotion> findAll(Pageable pageable) {
        return promotionRepository.findAll(pageable);
    }

    @Override
    public Optional<Promotion> findById(Long id) {
        return promotionRepository.findById(id);
    }

    @Override
    public Promotion save(Promotion promotion) {
        return promotionRepository.save(promotion);
    }

    @Override
    public void deleteById(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    public Page<Promotion> searchPromotions(BigDecimal discountAmount, java.time.LocalDate startDate, java.time.LocalDate endDate, Pageable pageable) {
        return promotionRepository.searchPromotions(discountAmount, startDate, endDate, pageable);
    }
}
