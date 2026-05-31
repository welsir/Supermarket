package com.supermarket.promotion;

import com.supermarket.entity.CartItem;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class GlobalFullReductionPromotion implements Promotion {
    private BigDecimal threshold;
    private BigDecimal reduction;

    public GlobalFullReductionPromotion(BigDecimal threshold, BigDecimal reduction) {
        this.threshold = threshold;
        this.reduction = reduction;
    }

    @Override
    public String getName() {
        return "全场满" + threshold + "减" + reduction;
    }

    @Override
    public PromotionLevel getLevel() {
        return PromotionLevel.GLOBAL_LAST;
    }

    @Override
    public int getPriority() {
        return 2;
    }

    @Override
    public BigDecimal calculateDiscount(CartItem item, BigDecimal currentGlobalTotal) {
        if (currentGlobalTotal.compareTo(threshold) >= 0) {
            BigDecimal ratio = item.finalSubtotal.divide(currentGlobalTotal, 4, RoundingMode.HALF_UP);
            int count = currentGlobalTotal.divide(threshold, 0, RoundingMode.DOWN).intValue();
            BigDecimal totalReduction = new BigDecimal(count).multiply(reduction);
            return totalReduction.multiply(ratio).setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }
}
