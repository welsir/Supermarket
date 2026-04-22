package strategy;

import java.math.BigDecimal;

// 计价策略接口
public interface PricingStrategy {
    // 计算最终价格
    BigDecimal calculate(BigDecimal originalPrice);

    // 获取策略名称（用于标识）
    String getType();
}
