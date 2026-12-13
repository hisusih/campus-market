package com.example.demo.dto;

import java.math.BigDecimal;

public record ProductPublishDTO(
        Integer categoryId,
        String name,
        String description,
        BigDecimal price,
        String image
) {
}