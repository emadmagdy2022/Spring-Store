package com.spring_store.mappers;

import com.spring_store.dtos.ProductDto;
import com.spring_store.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id",target = "categoryId")
    ProductDto toDto(Product product);
}
