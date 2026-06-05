package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.*;
import com.example.LinkedIn.LinkedIn.service.CommentService;
import com.example.LinkedIn.LinkedIn.service.LikeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/likes")
public class LikeController {

    private final LikeService likeService;

    @PostMapping("posts/{id}")
    public ResponseEntity<LikeDTO> addLike(
            @Valid @RequestBody AddLikeDTO addLikeDTO,
            @PathVariable Long id){

        return ResponseEntity.status(HttpStatus.CREATED).body(likeService.addLike(id, addLikeDTO));
    }

    @DeleteMapping("/{likeId}")
    public ResponseEntity<String> deleteLike(
            @PathVariable Long likeId)
    {
        likeService.deleteLike(likeId);
        return ResponseEntity.ok("Like deleted successfully");
    }

}
