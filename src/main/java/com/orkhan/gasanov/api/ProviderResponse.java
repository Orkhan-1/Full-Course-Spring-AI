package com.orkhan.gasanov.api;

import java.util.List;

public record ProviderResponse(
        String profile,
        String provider,
        List<String> activeProfiles) {
}
