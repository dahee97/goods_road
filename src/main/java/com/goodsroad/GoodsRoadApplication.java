package com.goodsroad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class GoodsRoadApplication {
    public static void main(String[] args) {
        SpringApplication.run(GoodsRoadApplication.class, args);
    }
}
