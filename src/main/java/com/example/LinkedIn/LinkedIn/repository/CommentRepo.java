package com.example.LinkedIn.LinkedIn.repository;

import com.example.LinkedIn.LinkedIn.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepo extends JpaRepository<Comment, Long> {
    List<Comment> findByPost_Id(long postId);
}
