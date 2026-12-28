package com.claude.aiagent.util;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository pr;

    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        // Method body only runs on a cache miss
        return pr.fetchFromDatabase(id);
    }
}