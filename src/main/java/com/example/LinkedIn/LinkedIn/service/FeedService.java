package com.example.LinkedIn.LinkedIn.service;


import com.example.LinkedIn.LinkedIn.dto.PostDTO;

import java.util.List;

public interface FeedService {
    List<PostDTO> getFeedForUser(Long userId);
}
