package factory;


import strategy.PricingStrategy;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// 策略工厂

public class PricingStrategyFactory {
    private final Map<String, PricingStrategy> strategyMap;

    // Spring 会自动将所有实现了 PricingStrategy 的 Bean 注入进来
    public PricingStrategyFactory(List<PricingStrategy> strategyList) {
        this.strategyMap = strategyList.stream()
                .collect(Collectors.toMap(
                        PricingStrategy::getType, // Key: 策略类型名
                        strategy -> strategy      // Value: 策略实例
                ));
    }

    public PricingStrategy getStrategy(String type) {
        PricingStrategy strategy = strategyMap.get(type);
        if (strategy == null) {
            throw new IllegalArgumentException("未知的促销策略: " + type);
        }
        return strategy;
    }
}
