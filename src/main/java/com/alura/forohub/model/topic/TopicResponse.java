package com.alura.forohub.model.topic;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record TopicResponse(Long id,
                            String title,
                            String message,
                            Course course,
                            TopicStatus status,
                            @JsonFormat(pattern = "MMMM dd, yyyy - HH:mm")
                            LocalDateTime creationDate,
                            Long authorId) {

    public TopicResponse(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCourse(),
                topic.getStatus(),
                topic.getCreationDate(),
                topic.getAuthor().getId());

    }
}
