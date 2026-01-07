package com.flance_app.flancetestapi.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private int status;
    private T data;
    private LocalDateTime timestamp;

    public static <T> ApiResponse<T> success(
            String message,
            int status,
            T data
    ) {
        return new ApiResponse<>(
                true,
                message,
                status,
                data,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(
            String message,
            int status,
            T data
    ) {
        return new ApiResponse<>(
                false,
                message,
                status,
                data,
                LocalDateTime.now()
        );
    }
}
