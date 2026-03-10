package com.alura.forohub.model.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicDto(
        @NotBlank
        String title,
        @NotBlank
        String message,
        @NotBlank
        Course course,
        @NotBlank
        Long authorId
) {

}
