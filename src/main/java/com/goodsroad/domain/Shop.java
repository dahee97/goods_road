package com.goodsroad.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="shops")
public class Shop extends BaseTime {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name;
    private String category;
    private String address;
    private Double lat;
    private Double lng;
}
