package com.BootCampAPI.MiniShopping.domain.service.impl;

import com.BootCampAPI.MiniShopping.domain.dao.ProductDao;
import com.BootCampAPI.MiniShopping.domain.dto.ProductDto;
import com.BootCampAPI.MiniShopping.domain.entity.Product;
import com.BootCampAPI.MiniShopping.domain.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;


import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    private final ModelMapper mapper;

    @Override
    public ProductDto createProduct(ProductDto dto) {
        Product product = mapper.map(dto, Product.class);
        return mapper.map(productDao.save(product), ProductDto.class);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto dto) {
        Product product = productDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(BigDecimal.valueOf(dto.getPrice()));
        product.setStock(dto.getStock());
        return mapper.map(productDao.save(product), ProductDto.class);
    }

    @Override
    public void deleteProduct(Long id) {
        productDao.deleteById(id);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productDao.findAll()
                .stream()
                .map(p -> mapper.map(p, ProductDto.class))
                .toList();
    }

    @Override
    public ProductDto getProductById(Long id) {
        return productDao.findById(id)
                .map(p -> mapper.map(p, ProductDto.class))
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}
