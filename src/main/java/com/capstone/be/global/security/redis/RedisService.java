package com.capstone.be.global.security.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, String> redisTemplate;

    @Value("${spring.jwt.refresh-token.expire-time}") // 1000 * 60 * 60 * 24 * 7 = 7일
    private Long REFRESH_TOKEN_EXPIRE_TIME;

    private final String PREFIX = "refresh:";


    public void set(Long userId, String refreshToken) {

        String key = PREFIX + userId;

        redisTemplate.opsForValue()
                .set(key, refreshToken, Duration.ofMillis(REFRESH_TOKEN_EXPIRE_TIME));
    }


    public String get(String userId) {
        return redisTemplate.opsForValue().get(PREFIX + userId);
    }


    public void delete(String userId) {
        redisTemplate.delete(PREFIX + userId);
    }
}
