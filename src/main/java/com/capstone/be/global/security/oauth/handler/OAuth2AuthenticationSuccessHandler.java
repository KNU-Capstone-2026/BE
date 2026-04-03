package com.capstone.be.global.security.oauth.handler;

import com.capstone.be.global.security.jwt.JwtUtil;
import com.capstone.be.global.security.oauth.domain.CustomOAuth2User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2AuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {


        log.info("OAuth2 성공 핸들러 실행");

        CustomOAuth2User userDetails = (CustomOAuth2User) authentication.getPrincipal();

        log.info("OAuth2 성공 핸들러 실행 2");

        String accessToken = jwtUtil.createAccessToken(
                userDetails.getUserId(),
                userDetails.getAuthorities().toString()
        );

        String refreshToken = jwtUtil.createRefreshToken(
                userDetails.getUserId(),
                userDetails.getAuthorities().toString()
        );

        // JSON 응답 설정
        response.setContentType("application/json;charset=UTF-8");

        // Swagger 테스트용 헤더
        response.addHeader("Authorization", "Bearer " + accessToken);

        String json = String.format(
                "{\"accessToken\":\"%s\",\"refreshToken\":\"%s\"}",
                accessToken, refreshToken
        );

        response.getWriter().write(json);
    }
}
