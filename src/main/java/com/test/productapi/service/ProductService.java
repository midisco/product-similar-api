package com.test.productapi.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.test.productapi.client.ProductApiClient;
import com.test.productapi.model.Product;

@Service
public class ProductService {
    private final ProductApiClient apiClient;

    public ProductService(ProductApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<Product> getSimilarProducts(String id) {
        List<Integer> ids = apiClient.getSimilarIds(id);

        return ids.parallelStream()
                .map(productId -> apiClient.getProduct(String.valueOf(productId)))
                .collect(Collectors.toList());
    }

}
