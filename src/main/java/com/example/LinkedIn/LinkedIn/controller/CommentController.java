package com.example.LinkedIn.LinkedIn.controller;

import com.example.LinkedIn.LinkedIn.dto.AddCommentDTO;
import com.example.LinkedIn.LinkedIn.dto.CommentDTO;
import com.example.LinkedIn.LinkedIn.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comments")
public class CommentController {

    private final CommentService commentService;

    @PostMapping("posts/{id}")
    public ResponseEntity<CommentDTO> createComment
            (@PathVariable long id,
            @Valid @RequestBody AddCommentDTO addCommentDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.createNewComment(id, addCommentDTO));
    }

    @GetMapping("posts/{id}")
    public ResponseEntity<List<CommentDTO>>getCommentByPostId(
            @PathVariable long id){
        return ResponseEntity.ok(commentService.getCommentsByPostId(id));
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long commentId)
    {
        commentService.deleteComment(commentId);
        return ResponseEntity.ok("Comment deleted successfully");
    }
}
