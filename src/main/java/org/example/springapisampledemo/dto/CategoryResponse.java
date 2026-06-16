package org.example.springapisampledemo.dto;

public record CategoryResponse(
        Integer id,
        String name,
        String description,
        Boolean isActive
) {
}
