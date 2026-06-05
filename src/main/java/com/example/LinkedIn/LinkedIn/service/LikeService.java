package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddLikeDTO;
import com.example.LinkedIn.LinkedIn.dto.CommentDTO;
import com.example.LinkedIn.LinkedIn.dto.LikeDTO;
import jakarta.validation.Valid;

public interface LikeService {

    LikeDTO addLike(Long id, @Valid AddLikeDTO addLikeDTO);

    void deleteLike(Long likeId);
}
