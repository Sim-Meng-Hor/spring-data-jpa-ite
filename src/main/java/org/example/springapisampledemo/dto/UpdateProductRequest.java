package org.example.springapisampledemo.dto;

public record UpdateProductRequest(
        String name,
        String description,
        Float price
) {
}
