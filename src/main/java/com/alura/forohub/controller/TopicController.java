package com.alura.forohub.controller;

import com.alura.forohub.model.topic.*;
import com.alura.forohub.model.user.User;
import com.alura.forohub.model.user.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;

    public TopicController(TopicRepository topicRepository, UserRepository userRepository) {
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
    }

    // CREATE
    @PostMapping
    @Transactional
    public ResponseEntity<TopicResponse> createTopic(@RequestBody TopicDto topicDto,
                                                     UriComponentsBuilder uriComponentsBuilder) {

        User author = userRepository.findById(topicDto.authorId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Topic topic = new Topic(topicDto, author);
        topicRepository.save(topic);

        TopicResponse topicResponse = new TopicResponse(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCourse(),
                topic.getStatus(),
                topic.getCreationDate(),
                topic.getAuthor().getId()
        );

        URI url = uriComponentsBuilder.path("/topics/{id}").buildAndExpand(topic.getId()).toUri();
        return ResponseEntity.created(url).body(topicResponse);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<TopicListDto>> getAllTopics() {
        return ResponseEntity.ok(topicRepository.findAll().stream().map(TopicListDto::new).toList());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<TopicResponse> getTopicById(@PathVariable Long id) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic not found"));
        return ResponseEntity.ok(new TopicResponse(topic));
    }

    // UPDATE
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity updateTopic(@PathVariable Long id,
                                      @RequestBody UpdateTopicDto updateTopicDto) {

        Topic topic = topicRepository.getReferenceById(id);
        topic.updateTopic(updateTopicDto);

        return ResponseEntity.ok(new TopicResponse(topic));
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity deleteTopic(@PathVariable Long id) {
        Topic topic = topicRepository.getReferenceById(id);
        return ResponseEntity.noContent().build();

    }
}
