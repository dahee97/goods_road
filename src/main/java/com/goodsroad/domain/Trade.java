package com.goodsroad.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="trades")
public class Trade extends BaseTime {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String itemName;
    private int price;
    private String status; // 판매중 / 거래완료

    @ManyToOne @JoinColumn(name="seller_id")
    private User seller;
}
