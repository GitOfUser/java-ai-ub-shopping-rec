package com.example.rec.model;

import java.util.List;

public class Product {
    private Long id;
    private String name;
    private String category;
    private double price;
    private List<String> tags;
    private double boostedScore = 1.0;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public double getBoostedScore() {
        return boostedScore;
    }

    public void setBoostedScore(double boostedScore) {
        this.boostedScore = boostedScore;
    }

    public Product withBoost(double boost) {
        this.boostedScore = boost;
        return this;
    }
}
