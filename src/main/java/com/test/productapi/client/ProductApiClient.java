package com.test.productapi.client;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.test.productapi.model.Product;

@Component
public class ProductApiClient {
    private final RestTemplate apiClient = new RestTemplate();

    public List<Integer> getSimilarIds(String id) {
        return apiClient.getForObject("http://localhost:3001/product/" + id + "/similarids", List.class);
    }

    public Product getProduct(String id) {
        return apiClient.getForObject("http://localhost:3001/product/" + id, Product.class);
    }
}
