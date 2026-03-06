package com.example.rec.service;

import com.example.rec.model.Product;
import com.example.rec.model.UserProfile;
import org.apache.mahout.cf.taste.common.TasteException;
import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.impl.neighborhood.NearestNUserNeighborhood;
import org.apache.mahout.cf.taste.impl.recommender.GenericUserBasedRecommender;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.similarity.UserSimilarity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class HybridRecommender {
    private static final double CF_WEIGHT = 0.4;
    private static final double CB_WEIGHT = 0.3;
    private static final double DL_WEIGHT = 0.3;

    @Autowired
    private ProductService productService;

    @Autowired
    private ProfileService profileService;

    @Autowired
    private DeepSeekClient deepSeekClient;

    public List<Product> recommend(Long userId) {
        List<Product> cfItems = collaborativeFiltering(userId);
        List<Product> cbItems = contentBasedFiltering(userId);
        List<Product> dlItems = deepLearningRecommend(userId);
        return mergeRecommendations(cfItems, cbItems, dlItems);
    }

    private List<Product> collaborativeFiltering(Long userId) {
        // 简化实现，实际项目中应使用真实的DataModel和相似度计算
        return productService.getPopularItems(20);
    }

    private List<Product> contentBasedFiltering(Long userId) {
        // 简化实现，实际项目中应基于用户偏好和商品特征进行匹配
        return productService.getPopularItems(20);
    }

    private List<Product> deepLearningRecommend(Long userId) {
        UserProfile profile = profileService.getProfile(userId);
        String prompt = String.format("""
                用户特征：
                - 历史购买：%s
                - 常逛品类：%s
                - 价格敏感度：%.2f
                请推荐5件最符合用户品味的商品，要求：
                1. 排除已购商品
                2. 包含至少1件轻奢品（当敏感度<0.3时）
                3. 返回JSON格式：{"products":[{"id":1, "reason":"匹配您的风格"}]}
                """, profile.getPurchaseHistory(),
                profile.getTopCategories(),
                profile.getPriceSensitivity());
        return parseDeepSeekResponse(deepSeekClient.chatCompletion(prompt));
    }

    private List<Product> mergeRecommendations(List<Product> cfItems, List<Product> cbItems, List<Product> dlItems) {
        // 简化实现，实际项目中应根据权重进行加权融合
        List<Product> result = new ArrayList<>();
        result.addAll(cfItems.subList(0, Math.min(8, cfItems.size())));
        result.addAll(cbItems.subList(0, Math.min(6, cbItems.size())));
        result.addAll(dlItems.subList(0, Math.min(6, dlItems.size())));
        return result;
    }

    private List<Product> parseDeepSeekResponse(String response) {
        // 简化实现，实际项目中应解析JSON响应
        return new ArrayList<>();
    }

    public List<Product> handleColdStart(Long userId) {
        if (!profileService.hasHistory(userId)) {
            return productService.getPopularItems(10);
        }
        UserService.User user = userService.getUser(userId);
        if (user.getTags().contains("new_parent")) {
            return productService.getCategoryItems("母婴", 5);
        }
        return recommend(userId);
    }

    private List<Product> injectDiversity(List<Product> items) {
        List<Product> result = new ArrayList<>(items.subList(0, Math.min(8, items.size())));
        if (items.size() > 3) {
            String dominantCategory = items.get(0).getCategory();
            Product diverseItem = productService.getRandomItemExclude(dominantCategory);
            if (diverseItem != null) {
                result.add(diverseItem);
            }
        }
        return result;
    }

    private List<Product> applySeasonalBoost(List<Product> items) {
        Season season = SeasonDetector.getCurrentSeason();
        return items.stream()
                .map(item -> {
                    if (item.getTags().contains(season.name().toLowerCase())) {
                        return item.withBoost(1.5);
                    }
                    return item;
                })
                .sorted((a, b) -> Double.compare(b.getBoostedScore(), a.getBoostedScore()))
                .collect(java.util.stream.Collectors.toList());
    }

    // 依赖的服务和类，实际项目中应单独实现
    @Autowired
    private UserService userService;

    private static class SeasonDetector {
        public static Season getCurrentSeason() {
            // 简化实现，实际项目中应根据日期计算季节
            return Season.SPRING;
        }
    }

    private enum Season {
        SPRING, SUMMER, AUTUMN, WINTER
    }
}
