package com.example.rec.service;

import com.example.rec.model.UserEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserProfileBuilder {
    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private RedisTimeSeriesClient tsClient;

    public void updateProfile(Long userId, UserEvent event) {
        double weight = switch(event.getType()) {
            case PURCHASE -> 5.0;
            case FAVORITE -> 3.0;
            case VIEW -> 1.0;
            default -> 0.0;
        };

        tsClient.add("user_pref:" + userId + ":" + event.getCategory(),
                System.currentTimeMillis(),
                weight
        );

        if (event.getPrice() > 0) {
            double sensitivity = calculatePriceSensitivity(userId, event.getPrice());
            redisTemplate.opsForHash().put("user:" + userId, "price_sensitivity",
                    sensitivity
            );
        }
    }

    private double calculatePriceSensitivity(Long userId, double currentPrice) {
        Double avgPrice = (Double) redisTemplate.opsForHash()
                .get("user:" + userId, "avg_price");
        if (avgPrice == null) return 0.5;
        return Math.min(1.0, Math.abs(currentPrice - avgPrice) / avgPrice);
    }
}
