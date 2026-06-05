package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddPostDTO;
import com.example.LinkedIn.LinkedIn.dto.PostDTO;
import com.example.LinkedIn.LinkedIn.entities.Post;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.PostRepo;
import com.example.LinkedIn.LinkedIn.repository.UserRepo;
import com.example.LinkedIn.LinkedIn.service.PostService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepo postRepo;
    private final ModelMapper modelMapper;
    private final UserRepo userRepo;


    @Override
    public PostDTO createNewPost(AddPostDTO addPostDTO) {

        userRepo.findById(addPostDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with the ID:" + addPostDTO.getUserId()));

        Post post = modelMapper.map(addPostDTO, Post.class);
        post.setCreatedAt(LocalDateTime.now());
        Post savedPost = postRepo.save(post);
        return modelMapper.map(savedPost, PostDTO.class);
    }

    @Override
    public PostDTO getPostById(Long postId) {
        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with ID:" + postId));

        PostDTO postDTO = modelMapper.map(post, PostDTO.class);
        postDTO.setUserId(post.getUser().getId());
        return postDTO;
    }

    @Override
    public void deletePost(Long postId) {
        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + postId));

        postRepo.delete(post);
    }

    @Override
    public Page<PostDTO> getPostsByUser(Long userId, int page, int size) {
        userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with the id" + userId));

        Pageable pageable = PageRequest.of(page, size);
        return postRepo.findByUserId(userId, pageable)
                .map(post -> modelMapper.map(post, PostDTO.class));
    }


}
