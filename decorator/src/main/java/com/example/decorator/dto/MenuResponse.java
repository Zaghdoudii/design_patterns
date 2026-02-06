package com.example.decorator.dto;

import java.util.List;

/**
 * DTO pour le menu du coffee shop.
 */
public record MenuResponse(
        List<MenuItem> baseBeverages,
        List<MenuItem> extras
) {
    public record MenuItem(
            String name,
            String description,
            double price,
            int calories
    ) {}
}
