package com.alura.forohub.model.topic;

public record TopicListDto(Long id, String title, Course course, TopicStatus status) {
    public TopicListDto(Topic topic){
        this(topic.getId(), topic.getTitle(), topic.getCourse(), topic.getStatus());
    }
}
