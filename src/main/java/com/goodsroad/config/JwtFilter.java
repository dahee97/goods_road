package com.goodsroad.config;

import com.goodsroad.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        try {
            String token = jwtService.extractToken(request);
            if (token != null && jwtService.validateToken(token)) {
                // 유효한 토큰일 때 처리 (UserDetails 인증 로직은 이후 확장 가능)
            }
        } catch (Exception ignored) { }

        filterChain.doFilter(request, response);
    }
}
