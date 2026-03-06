package com.example.rec.service;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Component
public class CacheManager {
    private Map<String, Object> cache = new HashMap<>();

    public <T> T get(String key) {
        // 简化实现，实际项目中应使用Redis或其他缓存
        return (T) cache.get(key);
    }

    public <T> void put(String key, T value, Duration duration) {
        // 简化实现，实际项目中应使用Redis或其他缓存
        cache.put(key, value);
    }
}
