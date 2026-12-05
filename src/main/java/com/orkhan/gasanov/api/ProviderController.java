package com.orkhan.gasanov.api;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProviderController {

    private final Environment environment;

    public ProviderController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/provider")
    public ProviderResponse provider() {
        List<String> profiles = Arrays.asList(environment.getActiveProfiles());
        if (profiles.isEmpty()) {
            profiles = Arrays.asList(environment.getDefaultProfiles());
        }

        String profile = profiles.stream().findFirst().orElse("unknown");
        return new ProviderResponse(
                profile,
                displayName(profile),
                profiles
        );
    }

    private String displayName(String profile) {
        return switch (profile.toLowerCase(Locale.ROOT)) {
            case "gemini" -> "Google Gemini";
            case "openai" -> "OpenAI";
            case "anthropic" -> "Anthropic Claude";
            case "ollama" -> "Ollama (local model)";
            case "openrouter" -> "OpenRouter (OpenAI-compatible API)";
            default -> "Unknown provider";
        };
    }
}
