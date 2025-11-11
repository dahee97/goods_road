package com.goodsroad.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="reviews")
public class Review extends BaseTime {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String content;
    private int rating;

    @ManyToOne @JoinColumn(name="user_id") private User user;
    @ManyToOne @JoinColumn(name="shop_id") private Shop shop;
}
