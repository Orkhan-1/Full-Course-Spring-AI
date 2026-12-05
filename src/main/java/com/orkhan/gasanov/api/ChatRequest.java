package com.orkhan.gasanov.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChatRequest(
        @NotBlank(message = "message must not be blank")
        @Size(max = 5000, message = "message must be 5,000 characters or fewer")
        String message) {
}
