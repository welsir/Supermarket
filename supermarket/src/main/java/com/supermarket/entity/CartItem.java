package com.supermarket.entity;

import java.math.BigDecimal;

public class CartItem {
    public String name;
    public BigDecimal unitPrice;
    public int quantity;
    public BigDecimal originalSubtotal;
    public BigDecimal finalSubtotal;

    public CartItem(String name, BigDecimal unitPrice, int quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.originalSubtotal = unitPrice.multiply(new BigDecimal(quantity));
        this.finalSubtotal = this.originalSubtotal;
    }
}
