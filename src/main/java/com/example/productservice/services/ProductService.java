package com.example.productservice.services;

import com.example.productservice.dto.ProductResponseDTO;

public interface ProductService {
    ProductResponseDTO getProductById(Long id);
}
