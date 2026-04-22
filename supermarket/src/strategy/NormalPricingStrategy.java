package strategy;



import java.math.BigDecimal;

// 1. 正常计价策略

public class NormalPricingStrategy implements PricingStrategy {
    @Override
    public BigDecimal calculate(BigDecimal originalPrice) {
        return originalPrice;
    }

    @Override
    public String getType() {
        return StrategyType.NORMAL.name();
    }
}
