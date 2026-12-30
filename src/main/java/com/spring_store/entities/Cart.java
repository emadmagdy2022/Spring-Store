package com.spring_store.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;


@Entity
@Getter
@Setter
@Table(name = "carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="id" , nullable = false,length = 16)
    private UUID id;

    @Column(name="date_created",insertable = false,updatable = false)
    private Date date_created;

    @OneToMany(mappedBy = "cart")
    private Set<CartItem> cartItems = new LinkedHashSet<>();


}
