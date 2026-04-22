# 超市购物计价系统

## 设计模式：策略模式 + 简单工厂模式

## 项目结构

```
supermarket/src/
├── Main.java                              # 入口，验证四个场景
├── fruit/                                 # 商品模块
│   ├── Fruit.java                         # 抽象类
│   ├── Apple.java                         # 苹果 8元/斤
│   ├── Strawberry.java                    # 草莓 13元/斤（支持单品折扣）
│   └── Mango.java                         # 芒果 20元/斤
├── strategy/                              # 策略模块
│   ├── StrategyType.java                  # 策略类型枚举
│   ├── PricingStrategy.java               # 策略接口
│   ├── NormalPricingStrategy.java         # 正常计价
│   └── FullReductionPricingStrategy.java  # 满减策略
├── factory/
│   └── PricingStrategyFactory.java        # 策略工厂（Map注册，无switch-case）
└── cart/
    └── ShoppingCart.java                  # 购物车 Context
```

## 场景验证

| 顾客 | 商品 | 策略 | 预期金额 |
|------|------|------|----------|
| A | 苹果3斤 + 草莓2斤 | 正常计价 | 50.00 元 |
| B | 苹果2斤 + 草莓3斤 + 芒果1斤 | 正常计价 | 75.00 元 |
| C | 苹果2斤 + 草莓(8折)3斤 + 芒果1斤 | 正常计价 | 67.20 元 |
| D | 苹果5斤 + 草莓(8折)4斤 + 芒果2斤 | 满100减10 | 111.60 元 |

## 编译与运行

```bash
cd supermarket/src
javac fruit/*.java strategy/*.java factory/*.java cart/*.java Main.java
java -ea Main
```
