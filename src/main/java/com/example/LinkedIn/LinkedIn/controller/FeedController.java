package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.PostDTO;
import com.example.LinkedIn.LinkedIn.service.FeedService;
import com.example.LinkedIn.LinkedIn.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/feed")
public class FeedController {

    private final PostService postService;
    private final FeedService feedService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<PostDTO>> getFeedForUser
        (@PathVariable Long userId) {

        return ResponseEntity.ok(feedService.getFeedForUser(userId));
    }
}
