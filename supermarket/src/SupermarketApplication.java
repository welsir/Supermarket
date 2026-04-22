import cart.ShoppingCart;
import factory.PricingStrategyFactory;
import fruit.Apple;
import fruit.Mango;
import fruit.Strawberry;
import strategy.DiscountPricingStrategy;
import strategy.FullReductionPricingStrategy;
import strategy.NormalPricingStrategy;
import strategy.PricingStrategy;
import strategy.StrategyType;

import java.util.List;


public class SupermarketApplication {
    public static void main(String[] args) {
     
        PricingStrategyFactory factory = createStrategyFactory();
        ShoppingCart cart = new ShoppingCart(factory);

        System.out.println("顾客A (正常购买)");
        cart.setStrategy(StrategyType.NORMAL.name());
        cart.addItem(new Apple(), 5);
        cart.addItem(new Strawberry(), 2);
        System.out.println("总价: " + cart.getTotalPrice() + " (预期: 66.00)");

        System.out.println(" \n顾客B (增加芒果)");
        cart = new ShoppingCart(factory); 
        cart.setStrategy(StrategyType.NORMAL.name());
        cart.addItem(new Apple(), 3);
        cart.addItem(new Strawberry(), 4);
        cart.addItem(new Mango(), 1);
        System.out.println("总价: " + cart.getTotalPrice() + " (预期: 96.00)");

        System.out.println("\n 题目3: 顾客C (全场8折模拟)");
        cart = new ShoppingCart(factory);
        cart.setStrategy(StrategyType.DISCOUNT.name()); 
        cart.addItem(new Apple(), 2);
        cart.addItem(new Strawberry(), 5);
        cart.addItem(new Mango(), 2);
        System.out.println("总价: " + cart.getTotalPrice() + " (原价121, 8折后: 96.80)");

        System.out.println("\n题目4: 顾客D (满100减10)");
        cart = new ShoppingCart(factory);
        cart.setStrategy(StrategyType.FULL_REDUCTION.name()); 
        cart.addItem(new Apple(), 5);
        cart.addItem(new Strawberry(), 5);
        cart.addItem(new Mango(), 3);
        System.out.println("总价: " + cart.getTotalPrice() + " (原价165, 减10后: 155.00)");
    }

    private static PricingStrategyFactory createStrategyFactory() {
        List<PricingStrategy> strategies = List.of(
            new NormalPricingStrategy(),
            new DiscountPricingStrategy(),
            new FullReductionPricingStrategy()
        );
        return new PricingStrategyFactory(strategies);
    }
}
