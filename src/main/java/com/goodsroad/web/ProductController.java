package com.goodsroad.web;

import com.goodsroad.domain.Product;
import com.goodsroad.domain.Shop;
import com.goodsroad.dto.ApiResult;
import com.goodsroad.repo.ProductRepository;
import com.goodsroad.repo.ShopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/products") @RequiredArgsConstructor
public class ProductController {
    private final ProductRepository products;
    private final ShopRepository shops;

    @GetMapping
    public ApiResult<List<Product>> list(@RequestParam(required=false) String q,
                                         @RequestParam(required=false) Long shopId){
        if (shopId != null) {
            Shop s = shops.findById(shopId).orElse(null);
            if (s == null) return ApiResult.ok(List.of());
            return ApiResult.ok(products.findByShop(s));
        }
        if (q != null && !q.isBlank()) return ApiResult.ok(products.findByTitleContainingIgnoreCase(q));
        return ApiResult.ok(products.findAll());
    }
}
