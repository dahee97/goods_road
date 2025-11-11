package com.goodsroad.dto;

public record ReviewCreateRequest(Long shopId, int rating, String content) { }
