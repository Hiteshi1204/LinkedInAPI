package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.Like;
import com.example.LinkedIn.LinkedIn.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepo extends JpaRepository<Like, Long> {

    boolean existsByUserIdAndPost_Id(Long userId, Long postId);
}
