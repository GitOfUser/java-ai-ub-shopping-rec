package com.example.rec.service;

import com.example.rec.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    public Product getProduct(long productId) {
        // 简化实现，实际项目中应从数据库获取
        Product product = new Product();
        product.setId(productId);
        product.setName("Product " + productId);
        product.setCategory("Category " + (productId % 5));
        product.setPrice(100.0 + productId * 10);
        return product;
    }

    public List<Product> getPopularItems(int count) {
        // 简化实现，实际项目中应基于销量或评分获取
        List<Product> products = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            products.add(getProduct(i));
        }
        return products;
    }

    public List<Product> getCategoryItems(String category, int count) {
        // 简化实现，实际项目中应根据分类获取商品
        List<Product> products = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            Product product = getProduct(i);
            product.setCategory(category);
            products.add(product);
        }
        return products;
    }

    public Product getRandomItemExclude(String category) {
        // 简化实现，实际项目中应随机获取排除指定分类的商品
        Product product = new Product();
        product.setId(999L);
        product.setName("Random Product");
        product.setCategory("Other Category");
        product.setPrice(150.0);
        return product;
    }
}
