package com.goodsroad.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ApiResult<T> {
    private boolean success;
    private T data;
    private String message;

    public static <T> ApiResult<T> ok(T data){ return new ApiResult<>(true, data, null); }
    public static <T> ApiResult<T> error(String msg){ return new ApiResult<>(false, null, msg); }
}
