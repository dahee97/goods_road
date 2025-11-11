package com.goodsroad.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="products")
public class Product extends BaseTime {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String title;
    private String brand;
    private String status;   // IN_STOCK / SOLD_OUT
    private String imageUrl;

    @ManyToOne @JoinColumn(name="shop_id")
    private Shop shop;
}
