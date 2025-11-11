package com.goodsroad.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthRequest {
    private String username;
    private String password;
    private String nickname;
}
