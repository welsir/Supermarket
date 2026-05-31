package com.supermarket;

import com.supermarket.service.SupermarketService;
import com.supermarket.ui.ConsoleUI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SupermarketApplication implements CommandLineRunner {

    @Autowired
    private SupermarketService supermarketService;

    public static void main(String[] args) {
        SpringApplication.run(SupermarketApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("========== 智慧超市系统 (Spring Boot + Redis) 启动 ==========");
        new ConsoleUI(supermarketService).start();
    }
}
