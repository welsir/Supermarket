package strategy;



import java.math.BigDecimal;
import java.math.RoundingMode;

// 3. 满减策略

public class FullReductionPricingStrategy implements PricingStrategy {
    private BigDecimal threshold = new BigDecimal("100");
    private BigDecimal reduction = new BigDecimal("10");

    public FullReductionPricingStrategy() {}

    public FullReductionPricingStrategy(BigDecimal threshold, BigDecimal reduction) {
        this.threshold = threshold;
        this.reduction = reduction;
    }

    @Override
    public BigDecimal calculate(BigDecimal originalPrice) {
        if (originalPrice.compareTo(threshold) >= 0) {
            // 计算满减次数：原价 / 门槛 (向下取整)
            int count = originalPrice.divide(threshold, 0, RoundingMode.DOWN).intValue();
            BigDecimal totalReduction = new BigDecimal(count).multiply(reduction);
            return originalPrice.subtract(totalReduction);
        }
        return originalPrice;
    }

    @Override
    public String getType() {
        return StrategyType.FULL_REDUCTION.name();
    }
}
