package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddCommentDTO;
import com.example.LinkedIn.LinkedIn.dto.CommentDTO;

import java.util.List;

public interface CommentService {
    void deleteComment(Long commentId);

    CommentDTO createNewComment(long id, AddCommentDTO addCommentDTO);

    List<CommentDTO> getCommentsByPostId(long id);
}
