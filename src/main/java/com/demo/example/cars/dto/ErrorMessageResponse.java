package com.demo.example.cars.dto;

public record ErrorMessageResponse(
        String message,
        int statusCode,
        long timestamp
) { }
