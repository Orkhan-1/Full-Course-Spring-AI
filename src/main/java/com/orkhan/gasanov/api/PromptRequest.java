package com.orkhan.gasanov.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PromptRequest(
        @NotBlank(message = "topic must not be blank")
        @Size(max = 200, message = "topic must be 200 characters or fewer")
        String topic,

        @NotBlank(message = "audience must not be blank")
        @Size(max = 120, message = "audience must be 120 characters or fewer")
        String audience,

        @NotBlank(message = "tone must not be blank")
        @Size(max = 80, message = "tone must be 80 characters or fewer")
        String tone) {
}
