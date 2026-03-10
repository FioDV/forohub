package com.alura.forohub.model.topic;

import jakarta.validation.constraints.NotNull;

public record UpdateTopicDto(
        @NotNull Long id,
        String message,
        TopicStatus status) {
}
