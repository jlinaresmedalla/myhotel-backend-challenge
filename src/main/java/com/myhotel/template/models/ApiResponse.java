package com.myhotel.template.models;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Objects;

public record ApiResponse<T>(
        LocalDateTime timestamp,
        boolean success,
        T data,
        ApiErrorDetails error
) {

    public ApiResponse {
        Objects.requireNonNull(timestamp, "timestamp is required");
        if (success && error != null) {
            throw new IllegalArgumentException("A successful response cannot contain error details");
        }
        if (!success && error == null) {
            throw new IllegalArgumentException("An unsuccessful response must contain error details");
        }
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse(LocalDateTime.now(), true, data, null);
    }

    public static ApiResponse error(HttpStatus status, String message, String path) {
        ApiErrorDetails details = new ApiErrorDetails(
                status.value(),
                status.getReasonPhrase(),
                message,
                path
        );
        return new ApiResponse(LocalDateTime.now(), false, null, details);
    }

    public record ApiErrorDetails(int status, String error, String message, String path) {
    }
}
