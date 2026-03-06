package com.example.rec.service;

import com.example.rec.model.UserProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProfileService {
    public UserProfile getProfile(Long userId) {
        // 简化实现，实际项目中应从Redis或数据库获取
        UserProfile profile = new UserProfile();
        profile.setUserId(userId);
        profile.setPurchaseHistory(new ArrayList<>(List.of("Product 1", "Product 2")));
        profile.setTopCategories(new ArrayList<>(List.of("Category 1", "Category 2")));
        profile.setPriceSensitivity(0.5);
        return profile;
    }

    public boolean hasHistory(Long userId) {
        // 简化实现，实际项目中应检查用户是否有历史行为
        return true;
    }
}
