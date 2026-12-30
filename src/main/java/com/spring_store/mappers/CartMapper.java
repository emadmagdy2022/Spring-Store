package com.spring_store.mappers;

import com.spring_store.dtos.CartDto;
import com.spring_store.entities.Cart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartMapper {
    CartDto toDto (Cart cart);
}
