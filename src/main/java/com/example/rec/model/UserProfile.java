package com.example.rec.model;

import java.util.List;

public class UserProfile {
    private Long userId;
    private List<String> purchaseHistory;
    private List<String> topCategories;
    private double priceSensitivity;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<String> getPurchaseHistory() {
        return purchaseHistory;
    }

    public void setPurchaseHistory(List<String> purchaseHistory) {
        this.purchaseHistory = purchaseHistory;
    }

    public List<String> getTopCategories() {
        return topCategories;
    }

    public void setTopCategories(List<String> topCategories) {
        this.topCategories = topCategories;
    }

    public double getPriceSensitivity() {
        return priceSensitivity;
    }

    public void setPriceSensitivity(double priceSensitivity) {
        this.priceSensitivity = priceSensitivity;
    }
}
