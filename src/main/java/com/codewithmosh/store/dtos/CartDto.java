package com.codewithmosh.store.dtos;

import com.codewithmosh.store.entities.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class CartDto {
    UUID id;
    List<CartItemDto> items = new ArrayList<>();
    BigDecimal totalPrice = BigDecimal.ZERO;

}
