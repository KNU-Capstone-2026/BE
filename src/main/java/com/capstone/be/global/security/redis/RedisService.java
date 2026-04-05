package com.capstone.be.global.security.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, String> redisTemplate;

    private static final String PREFIX = "refresh:";


    public void set(String userId, String refreshToken) {
        redisTemplate.opsForValue()
                .set(PREFIX + userId, refreshToken, Duration.ofDays(7));
    }


    public String get(String userId) {
        return redisTemplate.opsForValue().get(PREFIX + userId);
    }


    public void delete(String userId) {
        redisTemplate.delete(PREFIX + userId);
    }
}