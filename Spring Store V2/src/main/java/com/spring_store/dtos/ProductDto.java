package com.spring_store.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Long id;
    private String name;
    private BigDecimal price;
    private String description;
    private byte categoryId;

}
