package com.example.productservice.services.impl;

import com.example.productservice.dto.ProductResponseDTO;
import com.example.productservice.entities.Product;
import com.example.productservice.repositories.ProductRepository;
import com.example.productservice.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductResponseDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getSellPrice()
        );
    }
}
