package com.supermarket.ui;

import com.supermarket.entity.CartItem;
import com.supermarket.entity.Fruit;
import com.supermarket.entity.Order;
import com.supermarket.promotion.GlobalDiscountPromotion;
import com.supermarket.promotion.GlobalFullReductionPromotion;
import com.supermarket.service.SupermarketService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final SupermarketService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(SupermarketService service) {
        this.service = service;
    }

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.next();
            switch (choice) {
                case "1": manageFruits(); break;
                case "2": managePromotions(); break;
                case "3": doShopping(); break;
                case "0": System.out.println("退出系统。"); System.exit(0);
                default: System.out.println("无效输入。");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n========== 智慧超市控制台 ==========");
        System.out.println("1. 商品管理");
        System.out.println("2. 促销设置");
        System.out.println("3. 购物结算");
        System.out.println("0. 退出");
        System.out.print("请输入操作编号: ");
    }

    private void manageFruits() {
        while (true) {
            System.out.println("\n--- 商品管理 ---");
            System.out.println("1. 添加水果");
            System.out.println("0. 返回");
            System.out.print("选择: ");
            String op = scanner.next();
            if (op.equals("1")) {
                System.out.print("名称: "); String name = scanner.next();
                System.out.print("价格: "); BigDecimal price = new BigDecimal(scanner.next());
                service.addFruit(name, price);
            } else break;
        }
    }

    private void managePromotions() {
        while (true) {
            System.out.println("\n--- 促销设置 ---");
            System.out.println("1. 开启全场8折");
            System.out.println("2. 开启全场满100减10");
            System.out.println("3. 叠加模式 (8折+满减)");
            System.out.println("0. 清空促销");
            System.out.print("选择: ");
            String op = scanner.next();
            if (op.equals("1")) {
                service.clearPromotions();
                service.addPromotion(new GlobalDiscountPromotion(new BigDecimal("0.8")));
            } else if (op.equals("2")) {
                service.clearPromotions();
                service.addPromotion(new GlobalFullReductionPromotion(new BigDecimal("100"), new BigDecimal("10")));
            } else if (op.equals("3")) {
                service.clearPromotions();
                service.addPromotion(new GlobalDiscountPromotion(new BigDecimal("0.8")));
                service.addPromotion(new GlobalFullReductionPromotion(new BigDecimal("100"), new BigDecimal("10")));
            } else break;
        }
    }

    private void doShopping() {
        List<CartItem> cart = new ArrayList<>();
        System.out.println("\n--- 购物结算 ---");
        while (true) {
            System.out.print("输入水果名称 (或 'end' 结算): ");
            String name = scanner.next();
            if (name.equalsIgnoreCase("end")) break;
            Fruit fruit = service.getFruit(name);
            if (fruit == null) { System.out.println("> 商品不存在！"); continue; }
            System.out.print("输入斤数: "); int qty = Integer.parseInt(scanner.next());
            cart.add(new CartItem(name, fruit.getPrice(), qty));
        }
        if (!cart.isEmpty()) {
            Order order = service.checkout(cart);
            printReceipt(order);
        }
    }

    private void printReceipt(Order order) {
        System.out.println("\n========== 购物小票 ==========");
        System.out.printf("%-6s %-6s %-6s %-10s %-10s%n", "名称", "单价", "数量", "原价", "折后");
        System.out.println("--------------------------------------------------");
        for (CartItem item : order.items) {
            System.out.printf("%-6s %-6s %-6d %-10s %-10s%n",
                    item.name, item.unitPrice, item.quantity, item.originalSubtotal, item.finalSubtotal);
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("原价总计: ¥%.2f%n", order.totalOriginal);
        System.out.printf("实付金额: ¥%.2f%n", order.totalFinal);
        System.out.println("==============================");
    }
}
