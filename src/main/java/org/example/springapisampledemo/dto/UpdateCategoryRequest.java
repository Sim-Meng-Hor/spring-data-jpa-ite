package org.example.springapisampledemo.dto;

public record UpdateCategoryRequest(
        String name,
        String description,
        Boolean isActive
) {
}
