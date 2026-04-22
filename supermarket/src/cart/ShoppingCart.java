package cart;

import factory.PricingStrategyFactory;
import fruit.Fruit;
import strategy.PricingStrategy;
import strategy.StrategyType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// 购物车上下文

public class ShoppingCart {
    private final PricingStrategyFactory strategyFactory;

    // 商品列表
    private List<CartItem> items;

    private String currentStrategyType = StrategyType.NORMAL.name();
    public ShoppingCart(PricingStrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
        this.items = new ArrayList<>();
    }

    public void addItem(Fruit fruit, int jin) {
        if (jin >= 0) {
            items.add(new CartItem(fruit, jin));
        }
    }

    public void setStrategy(String type) {
        this.currentStrategyType = type;
    }

    // 计算总价
    public BigDecimal getTotalPrice() {
        // 1. 计算原始总价
        BigDecimal originalTotal = items.stream()
                .map(item -> item.getFruit().getPricePerJin().multiply(new BigDecimal(item.getJin())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 2. 获取策略并计算
        PricingStrategy strategy = strategyFactory.getStrategy(currentStrategyType);
        return strategy.calculate(originalTotal);
    }

    private static class CartItem {
        private final Fruit fruit;
        private final int jin;

        public CartItem(Fruit fruit, int jin) {
            this.fruit = fruit;
            this.jin = jin;
        }

        public Fruit getFruit() { return fruit; }
        public int getJin() { return jin; }
    }
}
