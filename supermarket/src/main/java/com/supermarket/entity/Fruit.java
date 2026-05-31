package com.supermarket.entity;

import java.io.Serializable;
import java.math.BigDecimal;

public class Fruit implements Serializable {
    private String id;
    private String name;
    private BigDecimal price;


    public Fruit(String name, BigDecimal price) {}

    public Fruit(String id,String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String getId() {return id;}
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
