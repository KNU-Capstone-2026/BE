package com.capstone.be.global.security.oauth.handler;

import com.capstone.be.global.security.jwt.JwtUtil;
import com.capstone.be.global.security.oauth.domain.CustomOAuth2User;
import com.capstone.be.global.security.redis.RedisService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.time.Duration;


@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2AuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;
    private final RedisService redisService;

    @Value("${app.oauth2.authorized-redirect-uri}")
    private String authorizedRedirectUri;

    @Value("${spring.jwt.refresh-token.expire-time}")
    private Long refreshTokenExpireTime;

    @Value("${app.cookie.secure:false}")
    private boolean secureCookie;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {


        CustomOAuth2User user = (CustomOAuth2User) authentication.getPrincipal();

        String accessToken = jwtUtil.createAccessToken(
                user.getUserId(),
                user.getRoleName()
        );

        String refreshToken = jwtUtil.createRefreshToken(
                user.getUserId(),
                user.getRoleName()
        );

        redisService.set(user.getUserId(), refreshToken);

        ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMillis(refreshTokenExpireTime))
                .build();

        String redirectUri = UriComponentsBuilder.fromUriString(authorizedRedirectUri)
                .fragment("accessToken=" + accessToken)
                .build()
                .toUriString();

        response.addHeader(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString());
        response.sendRedirect(redirectUri);
    }
}
