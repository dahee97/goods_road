package com.goodsroad.web;

import com.goodsroad.domain.Trade;
import com.goodsroad.domain.User;
import com.goodsroad.dto.ApiResult;
import com.goodsroad.dto.TradeCreateRequest;
import com.goodsroad.repo.TradeRepository;
import com.goodsroad.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/trades") @RequiredArgsConstructor
public class TradeController {
    private final TradeRepository trades;
    private final UserRepository users;

    @GetMapping
    public ApiResult<List<Trade>> list(){ return ApiResult.ok(trades.findAll()); }

    @PostMapping
    public ApiResult<Trade> create(@RequestBody TradeCreateRequest req){
        // 데모: 로그인 연동 전, seller는 demo 사용자로 고정/생성
        User seller = users.findByUsername("demo").orElseGet(() ->
                users.save(User.builder().username("demo").password("demo").nickname("데모").build()));
        Trade t = trades.save(Trade.builder()
                .itemName(req.itemName())
                .price(req.price())
                .status("판매중")
                .seller(seller)
                .build());
        return ApiResult.ok(t);
    }
}
