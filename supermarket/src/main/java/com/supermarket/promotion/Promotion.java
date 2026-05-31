package com.supermarket.promotion;

import com.supermarket.entity.CartItem;
import java.math.BigDecimal;

public interface Promotion {
    String getName();
    PromotionLevel getLevel();
    int getPriority();
    BigDecimal calculateDiscount(CartItem item, BigDecimal currentGlobalTotal);
}
