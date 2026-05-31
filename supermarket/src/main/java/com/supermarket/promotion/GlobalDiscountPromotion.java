package com.supermarket.promotion;

import com.supermarket.entity.CartItem;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class GlobalDiscountPromotion implements Promotion {
    private BigDecimal rate;

    public GlobalDiscountPromotion(BigDecimal rate) {
        this.rate = rate;
    }

    @Override
    public String getName() {
        return "全场" + rate.multiply(new BigDecimal("10")) + "折";
    }

    @Override
    public PromotionLevel getLevel() {
        return PromotionLevel.GLOBAL_LAST;
    }

    @Override
    public int getPriority() {
        return 1;
    }

    @Override
    public BigDecimal calculateDiscount(CartItem item, BigDecimal currentGlobalTotal) {
        BigDecimal rateOff = BigDecimal.ONE.subtract(rate);
        return item.finalSubtotal.multiply(rateOff).setScale(2, RoundingMode.HALF_UP);
    }
}
