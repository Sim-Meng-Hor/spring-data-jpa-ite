package org.example.springapisampledemo.dto;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record ErrorResponse<T>(
        LocalDateTime timeStamp,
        String message,
        T error,
        Integer status
) {
}
