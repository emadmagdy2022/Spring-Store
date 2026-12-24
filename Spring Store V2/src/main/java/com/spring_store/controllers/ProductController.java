package com.spring_store.controllers;

import com.spring_store.dtos.ProductDto;
import com.spring_store.mappers.ProductMapper;
import com.spring_store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @GetMapping
    public List<ProductDto> getAllProducts(
            @RequestParam(required = false,name = "category") Byte categoryId
    ){
        if (categoryId==null){
            return productRepository.findAllWithCategory()
                    .stream().map(productMapper::toDto)
                    .toList();
        }
        return productRepository.findByCategory_Id(categoryId)
                .stream().map(productMapper::toDto)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable Long id){
        return productRepository.findById(id)
                .map(productMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());

    }
}
