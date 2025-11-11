package com.goodsroad.web;

import com.goodsroad.domain.Shop;
import com.goodsroad.dto.ApiResult;
import com.goodsroad.repo.ShopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/shops") @RequiredArgsConstructor
public class ShopController {
    private final ShopRepository shops;

    @GetMapping
    public ApiResult<List<Shop>> list(){ return ApiResult.ok(shops.findAll()); }

    // 간단 근거리 검색: 모든 샵 불러와서 메모리에서 거리 계산 (H2 데모용)
    @GetMapping("/nearby")
    public ApiResult<List<Shop>> nearby(@RequestParam double lat,
                                        @RequestParam double lng,
                                        @RequestParam(defaultValue = "3") double radiusKm){
        List<Shop> all = shops.findAll();
        double R = 6371.0;
        var filtered = all.stream().filter(s -> {
            double dLat = Math.toRadians(s.getLat() - lat);
            double dLng = Math.toRadians(s.getLng() - lng);
            double a = Math.sin(dLat/2)*Math.sin(dLat/2)
                    + Math.cos(Math.toRadians(lat))*Math.cos(Math.toRadians(s.getLat()))
                    * Math.sin(dLng/2)*Math.sin(dLng/2);
            double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
            double dist = R * c;
            return dist <= radiusKm;
        }).toList();
        return ApiResult.ok(filtered);
    }
}
