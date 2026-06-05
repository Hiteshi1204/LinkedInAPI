package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddLikeDTO;
import com.example.LinkedIn.LinkedIn.dto.LikeDTO;
import com.example.LinkedIn.LinkedIn.entities.Like;
import com.example.LinkedIn.LinkedIn.entities.Post;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.LikeRepo;
import com.example.LinkedIn.LinkedIn.repository.PostRepo;
import com.example.LinkedIn.LinkedIn.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final LikeRepo likeRepo;
    private final ModelMapper modelMapper;
    private final PostRepo postRepo;

    @Override
    public LikeDTO addLike(Long id, AddLikeDTO addLikeDTO) {

        Post post = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Post not found with the ID: " + id));

        boolean alreadyLiked = likeRepo.existsByUserIdAndPost_Id(addLikeDTO.getUserId(), id);
        if (alreadyLiked) {
            throw new RuntimeException("User " + addLikeDTO.getUserId() +
                    " has already liked post " + id);
        }

        Like like = modelMapper.map(addLikeDTO, Like.class);
        like.setPost(post);

        Like savedLike = likeRepo.save(like);
        return modelMapper.map(savedLike, LikeDTO.class);
    }

    @Override
    public void deleteLike(Long likeId) {
        Like like = likeRepo.findById(likeId).
                orElseThrow(() -> new ResourceNotFoundException(
                        "Like not found with the ID: " + likeId));

        likeRepo.delete(like);
    }
}
