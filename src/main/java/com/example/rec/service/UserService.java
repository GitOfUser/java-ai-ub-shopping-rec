package com.example.rec.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    public User getUser(Long userId) {
        // 简化实现，实际项目中应从数据库获取
        User user = new User();
        user.setId(userId);
        user.setTags(List.of("new_parent"));
        return user;
    }

    public static class User {
        private Long id;
        private List<String> tags;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public List<String> getTags() {
            return tags;
        }

        public void setTags(List<String> tags) {
            this.tags = tags;
        }
    }
}
