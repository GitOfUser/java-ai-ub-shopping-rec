package com.example.rec.controller;

import com.example.rec.model.Product;
import com.example.rec.model.UserEvent;
import com.example.rec.service.CacheManager;
import com.example.rec.service.HybridRecommender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/recommend")
public class RecommendationController {
    @Autowired
    private HybridRecommender recommender;

    @Autowired
    private KafkaTemplate<String, UserEvent> kafkaTemplate;

    @Autowired
    private CacheManager cacheManager;

    @GetMapping("/personalized")
    public ResponseEntity<List<Product>> getRecommendations(@RequestParam Long userId,
                                                           @RequestParam(defaultValue = "10") int count) {
        String cacheKey = "rec:" + userId;
        List<Product> cached = cacheManager.get(cacheKey);
        if (cached != null) {
            return ResponseEntity.ok(cached);
        }
        List<Product> recommendations = recommender.recommend(userId)
                .stream()
                .limit(count)
                .toList();
        cacheManager.put(cacheKey, recommendations, Duration.ofMinutes(5));
        return ResponseEntity.ok(recommendations);
    }

    @PostMapping("/event")
    public ResponseEntity<Void> trackEvent(@RequestBody UserEvent event) {
        kafkaTemplate.send("user_events", event.getUserId().toString(), event);
        return ResponseEntity.accepted().build();
    }
}
