package com.BootCampAPI.MiniShopping.domain.service;

import com.BootCampAPI.MiniShopping.domain.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto createProduct(ProductDto dto);
    ProductDto updateProduct(Long id, ProductDto dto);
    void deleteProduct(Long id);
    List<ProductDto> getAllProducts();
    ProductDto getProductById(Long id);
}
