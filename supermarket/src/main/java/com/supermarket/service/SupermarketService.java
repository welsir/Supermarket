package com.supermarket.service;

import com.supermarket.entity.CartItem;
import com.supermarket.entity.Fruit;
import com.supermarket.entity.Order;
import com.supermarket.promotion.Promotion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SupermarketService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private final Map<String, Fruit> fruitInventory = new ConcurrentHashMap<>();
    private final List<Promotion> promotions = new ArrayList<>();

    @PostConstruct
    public void init() {
        addFruit("苹果", new BigDecimal("8.00"));
        addFruit("草莓", new BigDecimal("13.00"));
        addFruit("芒果", new BigDecimal("20.00"));

        Object cached = redisTemplate.opsForHash().get("system", "initialized");
        if (cached == null) {
            redisTemplate.opsForHash().put("system", "initialized", "true");
        }
    }

    public void addFruit(String name, BigDecimal price) {
        Fruit fruit = new Fruit(name, price);
        fruitInventory.put(name, fruit);
        redisTemplate.opsForHash().put("fruits", name, fruit);
    }

    public Fruit getFruit(String name) {
        Fruit fruit = fruitInventory.get(name);
        if (fruit == null) {
            fruit = (Fruit) redisTemplate.opsForHash().get("fruits", name);
            if (fruit != null) fruitInventory.put(name, fruit);
        }
        return fruit;
    }

    public void addPromotion(Promotion p) {
        promotions.add(p);
        promotions.sort(Comparator
                .comparing(Promotion::getLevel)
                .thenComparing(Promotion::getPriority));
    }

    public void clearPromotions() {
        promotions.clear();
    }

    public Map<String, Fruit> getInventory() {
        return fruitInventory;
    }

    public Order checkout(List<CartItem> cart) {
        if (cart.isEmpty()) return null;

        BigDecimal globalOriginalTotal = cart.stream()
                .map(item -> item.originalSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal currentGlobalTotal = globalOriginalTotal;

        for (Promotion p : promotions) {
            BigDecimal totalPromoDiscount = BigDecimal.ZERO;
            for (CartItem item : cart) {
                BigDecimal discount = p.calculateDiscount(item, currentGlobalTotal);
                item.finalSubtotal = item.finalSubtotal.subtract(discount);
                totalPromoDiscount = totalPromoDiscount.add(discount);
            }
            currentGlobalTotal = currentGlobalTotal.subtract(totalPromoDiscount);
        }

        BigDecimal finalTotal = cart.stream()
                .map(item -> item.finalSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new Order(cart, globalOriginalTotal, finalTotal);
    }
}
