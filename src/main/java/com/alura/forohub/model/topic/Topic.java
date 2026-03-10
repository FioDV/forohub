package com.alura.forohub.model.topic;

import com.alura.forohub.model.user.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "topics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String message;
    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TopicStatus status = TopicStatus.OPEN;
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Course course;




    public Topic(TopicDto topicDto, User author) {
        this.title = topicDto.title();
        this.message = topicDto.message();
        this.status = TopicStatus.OPEN;
        this.author = author;
        this.course = topicDto.course();
    }

    public void updateTopic(UpdateTopicDto updateTopicDto) {
        if (updateTopicDto.message() != null) {
            this.message = updateTopicDto.message();
        }
        if (updateTopicDto.status() != null) {
            this.status = updateTopicDto.status();
        }
    }
}
