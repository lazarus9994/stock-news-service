package com.stocknews;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
@EnableFeignClients(basePackages = "com.stocknews.client")
public class StockNewsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(StockNewsServiceApplication.class, args);
    }
}
