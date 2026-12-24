package com.orkhan.gasanov.api;

import java.util.List;

public record TopicExplanation(
        String topic,
        String definition,
        List<String> keyPoints,
        String example) {
}
