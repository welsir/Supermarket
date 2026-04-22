package strategy;



import java.math.BigDecimal;
import java.math.RoundingMode;


public class DiscountPricingStrategy implements PricingStrategy {
    private BigDecimal discountRate = new BigDecimal("0.8"); // 默认8折

    public DiscountPricingStrategy() {}

    // 允许通过构造函数或 Setter 注入折扣率，增加灵活性
    public DiscountPricingStrategy(BigDecimal rate) {
        this.discountRate = rate;
    }

    @Override
    public BigDecimal calculate(BigDecimal originalPrice) {
        // setScale 处理精度，HALF_UP 四舍五入
        return originalPrice.multiply(discountRate).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getType() {
        return StrategyType.DISCOUNT.name();
    }
}
