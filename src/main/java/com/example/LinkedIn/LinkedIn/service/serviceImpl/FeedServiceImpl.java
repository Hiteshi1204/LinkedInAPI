package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.PostDTO;
import com.example.LinkedIn.LinkedIn.entities.Post;
import com.example.LinkedIn.LinkedIn.repository.PostRepo;
import com.example.LinkedIn.LinkedIn.service.FeedService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedServiceImpl implements FeedService {

    private final PostRepo postRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getFeedForUser(Long userId) {
        List<Post> posts = postRepo.findAll();

        return posts.stream()
                .map(post -> modelMapper.map(post, PostDTO.class))
                .collect(Collectors.toList());
    }
}
