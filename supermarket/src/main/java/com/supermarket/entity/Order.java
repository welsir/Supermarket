package com.supermarket.entity;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    public List<CartItem> items;
    public BigDecimal totalOriginal;
    public BigDecimal totalFinal;

    public Order(List<CartItem> items, BigDecimal totalOriginal, BigDecimal totalFinal) {
        this.items = items;
        this.totalOriginal = totalOriginal;
        this.totalFinal = totalFinal;
    }
}
