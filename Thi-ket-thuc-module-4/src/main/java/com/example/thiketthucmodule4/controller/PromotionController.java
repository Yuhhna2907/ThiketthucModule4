package com.example.thiketthucmodule4.controller;

import com.example.thiketthucmodule4.model.Promotion;
import com.example.thiketthucmodule4.service.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;

import java.math.BigDecimal;

@Controller
@RequestMapping("/promotions")
public class PromotionController {

    @Autowired
    private PromotionService promotionService;

    @GetMapping
    public String listPromotions(@RequestParam(name = "discountAmount", required = false) BigDecimal discountAmount,
                                 @RequestParam(name = "startDate", required = false) java.time.LocalDate startDate,
                                 @RequestParam(name = "endDate", required = false) java.time.LocalDate endDate,
                                 @RequestParam(name = "page", defaultValue = "0") int page,
                                 Model model) {
        Pageable pageable = PageRequest.of(page, 5); // Lấy 5 bản ghi 1 trang theo yêu cầu
        Page<Promotion> promotions = promotionService.searchPromotions(discountAmount, startDate, endDate, pageable);
        
        model.addAttribute("promotions", promotions);
        model.addAttribute("discountAmount", discountAmount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        
        return "promotion/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "promotion/form";
    }

    @PostMapping("/save")
    public String savePromotion(@Valid @ModelAttribute("promotion") Promotion promotion, org.springframework.validation.BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (promotion.getStartDate() != null && promotion.getEndDate() != null) {
            if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
                bindingResult.rejectValue("endDate", "error.promotion", "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            }
        }

        if (bindingResult.hasErrors()) {
            return "promotion/form";
        }

        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("successMessage", "Thêm mới khuyến mãi thành công!");
        return "redirect:/promotions";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Promotion promotion = promotionService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid promotion Id:" + id));
        model.addAttribute("promotion", promotion);
        return "promotion/form";
    }

    @PostMapping("/delete/{id}")
    public String deletePromotion(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        promotionService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Xóa chương trình khuyến mãi thành công!");
        return "redirect:/promotions";
    }
}
