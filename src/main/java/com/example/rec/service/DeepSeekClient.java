package com.example.rec.service;

import org.springframework.stereotype.Component;

@Component
public class DeepSeekClient {
    public String chatCompletion(String prompt) {
        // 简化实现，实际项目中应调用DeepSeek API
        return "{\"products\":[{\"id\":1, \"reason\":\"匹配您的风格\"}]}";
    }
}
