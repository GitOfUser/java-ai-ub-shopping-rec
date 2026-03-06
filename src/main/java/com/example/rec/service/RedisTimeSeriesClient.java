package com.example.rec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisTimeSeriesClient {
    @Autowired
    private RedisTemplate redisTemplate;

    public void add(String key, long timestamp, double value) {
        // 简化实现，实际项目中应使用Redis Time Series模块
        redisTemplate.opsForZSet().add(key, value, timestamp);
    }
}
