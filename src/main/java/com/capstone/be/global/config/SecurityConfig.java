package com.capstone.be.global.config;

import com.capstone.be.global.security.oauth.application.CustomOAuth2UserService;
import com.capstone.be.global.security.oauth.handler.OAuth2AuthenticationSuccessHandler;
import com.capstone.be.global.security.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

//    private final JwtSecurityConfig jwtSecurityConfig;
//    private final SecurityExceptionConfig securityExceptionConfig;
//    private final SecurityAuditLogger securityAuditLogger;

//    private final OAuth2SecurityConfig oAuth2SecurityConfig;

    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2AuthenticationSuccessHandler oAuth2AuthenticationSuccessHandler;

    private final CorsConfigurationSource corsConfigurationSource;

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private static final String[] PUBLIC_URLS = {
            "/", "/v3/api-docs/**", "/swagger-ui.html",
            "/swagger-ui/**", "/api/auth/**",
            "/login/oauth2/**", "/oauth2/**","/favicon.ico",
            "/ws", "/ws/**"
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .headers(headers -> headers
                        .httpStrictTransportSecurity(
                                hsts -> hsts
                                        .includeSubDomains(true)    // 무조건 https 사용
                                        .maxAgeInSeconds(31536000)  // 사용시 1년동안 https 연결
                        )
                        // iframe 태그 방지
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                        // ContentType 설정을 서버가 준 그대로 실행
                        .contentTypeOptions(Customizer.withDefaults())
                        // 브라우저에서 해당 응답 저장 허용 여부
                        .cacheControl(Customizer.withDefaults())
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_URLS).permitAll()
                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                        .anyRequest().authenticated()
                )
                .oauth2Login(oauth -> oauth
                        .userInfoEndpoint(user -> user
                                .userService(customOAuth2UserService)
                        )
                        .successHandler(oAuth2AuthenticationSuccessHandler)
                )
                .addFilterBefore(jwtAuthenticationFilter, 
                        UsernamePasswordAuthenticationFilter.class
                );
//                )
//                .exceptionHandling(securityExceptionConfig::configure)
//                .apply(jwtSecurityConfig)
//                .addFilterBefore(securityAuditLogger, AuthorizationFilter.class)
        return http.build();
    }
}
