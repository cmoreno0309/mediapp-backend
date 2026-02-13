package com.mitocode.dto;

public record GenericResponse<T>(
        int status,
        T data
) {
}
