package com.goodsroad.web;

import com.goodsroad.domain.Review;
import com.goodsroad.domain.Shop;
import com.goodsroad.domain.User;
import com.goodsroad.dto.ApiResult;
import com.goodsroad.dto.ReviewCreateRequest;
import com.goodsroad.repo.ReviewRepository;
import com.goodsroad.repo.ShopRepository;
import com.goodsroad.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/reviews") @RequiredArgsConstructor
public class ReviewController {
    private final ReviewRepository reviews;
    private final ShopRepository shops;
    private final UserRepository users;

    @GetMapping
    public ApiResult<List<Review>> list(@RequestParam Long shopId){
        return ApiResult.ok(reviews.findByShopId(shopId));
    }

    @PostMapping
    public ApiResult<?> create(@RequestBody ReviewCreateRequest req){
        Shop shop = shops.findById(req.shopId()).orElse(null);
        if(shop==null) return ApiResult.error("존재하지 않는 매장입니다.");

        User u = users.findByUsername("demo").orElseGet(() ->
                users.save(User.builder().username("demo").password("demo").nickname("데모").build()));

        Review r = reviews.save(Review.builder()
                .shop(shop).user(u).rating(req.rating()).content(req.content()).build());
        return ApiResult.ok(r);
    }
}
