package com.spring_store.controllers;

import com.spring_store.dtos.CartDto;
import com.spring_store.entities.Cart;
import com.spring_store.mappers.CartMapper;
import com.spring_store.repositories.CartRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@AllArgsConstructor
@RestController
@RequestMapping(("/carts"))
public class CartController {

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;


    @PostMapping
    public ResponseEntity<CartDto> createCart(
            UriComponentsBuilder uriBuilder
    ){
        var cart = new Cart();
        cartRepository.save(cart);
        var cartDto = cartMapper.toDto(cart);

        var uri = uriBuilder.path("carts/{id}").buildAndExpand(cartDto.getId()).toUri();

        return  ResponseEntity.created(uri).body(cartDto);
    }
}
