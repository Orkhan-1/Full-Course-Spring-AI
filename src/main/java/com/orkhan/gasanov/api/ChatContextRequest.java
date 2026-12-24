package com.orkhan.gasanov.api;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record ChatContextRequest(
        @NotBlank(message = "systemMessage must not be blank")
        @Size(max = 2000, message = "systemMessage must be 2,000 characters or fewer")
        String systemMessage,

        @NotEmpty(message = "history must contain at least one earlier message")
        @Size(max = 20, message = "history must contain 20 messages or fewer")
        List<@Valid ConversationMessage> history,

        @NotBlank(message = "message must not be blank")
        @Size(max = 5000, message = "message must be 5,000 characters or fewer")
        String message) {
}
