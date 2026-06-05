package com.example.LinkedIn.LinkedIn.service.serviceImpl;

import com.example.LinkedIn.LinkedIn.dto.AddCommentDTO;
import com.example.LinkedIn.LinkedIn.dto.CommentDTO;
import com.example.LinkedIn.LinkedIn.dto.PostDTO;
import com.example.LinkedIn.LinkedIn.entities.Comment;
import com.example.LinkedIn.LinkedIn.entities.Post;
import com.example.LinkedIn.LinkedIn.exception.ResourceNotFoundException;
import com.example.LinkedIn.LinkedIn.repository.CommentRepo;
import com.example.LinkedIn.LinkedIn.repository.PostRepo;
import com.example.LinkedIn.LinkedIn.service.CommentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentServiceImpl implements CommentService {

    private final CommentRepo  commentRepo;
    private final ModelMapper modelMapper;
    private final PostRepo postRepo;

    @Override
    public CommentDTO createNewComment(long id, AddCommentDTO addCommentDTO) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Post not found with the ID: " + id));

        Comment comment = modelMapper.map(addCommentDTO, Comment.class);
        comment.setPost(post);
        comment.setCreatedAt(LocalDateTime.now());

        Comment savedComment = commentRepo.save(comment);
        return modelMapper.map(savedComment, CommentDTO.class);
    }

    @Override
    public List<CommentDTO> getCommentsByPostId(long id) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Post not found with the ID: " + id));

        List<Comment> comments = commentRepo.findByPost_Id(id);

        return comments.stream()
                .map(comment -> modelMapper.map(comment, CommentDTO.class))
                .collect(Collectors.toList());

    }

    @Override
    public void deleteComment(Long commentId) {

        Comment comment = commentRepo.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Comment not found with the ID: " + commentId));

        commentRepo.delete(comment);

    }
}
