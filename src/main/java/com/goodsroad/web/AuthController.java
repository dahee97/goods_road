package com.goodsroad.web;

import com.goodsroad.domain.User;
import com.goodsroad.dto.*;
import com.goodsroad.repo.UserRepository;
import com.goodsroad.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository users;
    private final JwtService jwt;
    private final BCryptPasswordEncoder encoder;

    @PostMapping("/signup")
    public ApiResult<?> signup(@RequestBody AuthRequest req){
        if(users.findByUsername(req.getUsername()).isPresent())
            return ApiResult.error("이미 존재하는 아이디입니다.");
        User u = User.builder()
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .nickname(req.getNickname())
                .build();
        users.save(u);
        return ApiResult.ok("회원가입 완료");
    }

    @PostMapping("/login")
    public ApiResult<AuthResponse> login(@RequestBody AuthRequest req){
        User u = users.findByUsername(req.getUsername())
                .orElse(null);
        if(u==null || !encoder.matches(req.getPassword(), u.getPassword()))
            return ApiResult.error("아이디/비밀번호가 올바르지 않습니다.");
        String token = jwt.createToken(u.getUsername());
        return ApiResult.ok(new AuthResponse(token, u.getUsername()));
    }
}
