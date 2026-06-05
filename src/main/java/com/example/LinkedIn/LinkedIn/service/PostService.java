package com.example.LinkedIn.LinkedIn.service;

import com.example.LinkedIn.LinkedIn.dto.AddPostDTO;
import com.example.LinkedIn.LinkedIn.dto.PostDTO;
import org.springframework.data.domain.Page;

public interface PostService {
    PostDTO createNewPost(AddPostDTO addPostDTO);

    PostDTO getPostById(Long postId);

    void deletePost(Long postId);

    Page<PostDTO> getPostsByUser(Long userId, int page, int size);
}
