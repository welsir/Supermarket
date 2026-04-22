package fruit;

import java.math.BigDecimal;

// 具体商品类 - 苹果
public class Apple extends Fruit {
    public Apple() {
        super("苹果", new BigDecimal("8.00"));
    }
}
