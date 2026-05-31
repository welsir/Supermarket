package com.supermarket.service;

import com.supermarket.entity.CartItem;
import com.supermarket.promotion.GlobalDiscountPromotion;
import com.supermarket.promotion.GlobalFullReductionPromotion;
import com.supermarket.promotion.Promotion;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("促销算法单元测试")
class PromotionTest {

    /**
     * 
     */
    @Test
    @DisplayName("测试组合促销：全场8折 + 满100减10")
    void testStackingDiscountAndReduction() {
        List<Promotion> promotions = new ArrayList<>();
        promotions.add(new GlobalDiscountPromotion(new BigDecimal("0.8")));
        promotions.add(new GlobalFullReductionPromotion(new BigDecimal("100"), new BigDecimal("10")));

        promotions.sort(Comparator
                .comparing(Promotion::getLevel)
                .thenComparing(Promotion::getPriority));

        // 20斤苹果，单价10元，总价200元
        CartItem apple = new CartItem("苹果", new BigDecimal("10.00"), 20);
        BigDecimal currentTotal = new BigDecimal("200.00");

        for (Promotion p : promotions) {
            BigDecimal discount = p.calculateDiscount(apple, currentTotal);
            apple.finalSubtotal = apple.finalSubtotal.subtract(discount);
            currentTotal = currentTotal.subtract(discount);
        }

        // 8折减40，剩160；满100减10，再减10；实付150
        BigDecimal totalDiscount = apple.originalSubtotal.subtract(apple.finalSubtotal);
        assertEquals(new BigDecimal("50.00"), totalDiscount);
    }

    @Test
    @DisplayName("测试单一满减：满100减10")
    void testSingleFullReduction() {
        List<Promotion> promotions = new ArrayList<>();
        promotions.add(new GlobalFullReductionPromotion(new BigDecimal("100"), new BigDecimal("10")));

        CartItem apple = new CartItem("苹果", new BigDecimal("10.00"), 15); // 150元
        BigDecimal currentTotal = new BigDecimal("150.00");

        for (Promotion p : promotions) {
            BigDecimal discount = p.calculateDiscount(apple, currentTotal);
            apple.finalSubtotal = apple.finalSubtotal.subtract(discount);
            currentTotal = currentTotal.subtract(discount);
        }

        // 满100减10，减一次10元
        BigDecimal totalDiscount = apple.originalSubtotal.subtract(apple.finalSubtotal);
        assertEquals(new BigDecimal("10.00"), totalDiscount);
    }

    @Test
    @DisplayName("测试单一折扣：全场8折")
    void testSingleDiscount() {
        List<Promotion> promotions = new ArrayList<>();
        promotions.add(new GlobalDiscountPromotion(new BigDecimal("0.8")));

        CartItem apple = new CartItem("苹果", new BigDecimal("10.00"), 2); // 20元
        BigDecimal currentTotal = new BigDecimal("20.00");

        for (Promotion p : promotions) {
            BigDecimal discount = p.calculateDiscount(apple, currentTotal);
            apple.finalSubtotal = apple.finalSubtotal.subtract(discount);
            currentTotal = currentTotal.subtract(discount);
        }

        // 8折，减4元
        BigDecimal totalDiscount = apple.originalSubtotal.subtract(apple.finalSubtotal);
        assertEquals(new BigDecimal("4.00"), totalDiscount);
    }
}
