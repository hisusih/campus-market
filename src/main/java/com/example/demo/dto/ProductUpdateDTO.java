package com.example.demo.dto;

import java.math.BigDecimal;

public record ProductUpdateDTO(
        Integer categoryId,
        String name,
        String description,
        BigDecimal price,
        String image
) {
}