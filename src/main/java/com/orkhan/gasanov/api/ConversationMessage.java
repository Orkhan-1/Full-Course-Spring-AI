package com.orkhan.gasanov.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ConversationMessage(
        @NotNull(message = "role is required")
        Role role,

        @NotBlank(message = "content must not be blank")
        @Size(max = 5000, message = "content must be 5,000 characters or fewer")
        String content) {

    public enum Role {
        USER,
        ASSISTANT
    }
}
