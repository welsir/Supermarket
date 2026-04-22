package fruit;

import java.math.BigDecimal;

// 商品抽象类
public abstract class Fruit {
    protected String name;
    protected BigDecimal pricePerJin; // 使用 BigDecimal 避免浮点数精度丢失

    public Fruit(String name, BigDecimal pricePerJin) {
        this.name = name;
        this.pricePerJin = pricePerJin;
    }

    public BigDecimal getPricePerJin() {
        return pricePerJin;
    }

    public String getName() {
        return name;
    }
}
