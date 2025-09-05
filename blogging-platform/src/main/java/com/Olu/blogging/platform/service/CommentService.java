package com.Olu.blogging.platform.service;

import com.Olu.blogging.platform.CustomException;
import com.Olu.blogging.platform.model.Comment;
import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import com.Olu.blogging.platform.repository.CommentRepository;
import com.Olu.blogging.platform.repository.PostRepository;
import com.Olu.blogging.platform.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private static final Logger log = LoggerFactory.getLogger(CommentService.class);
    @Autowired
    private CommentRepository repository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PostRepository postRepository;

    public Comment createComment(int userId,int postId,Comment comment){
        User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        Post post=postRepository.findById(postId).orElseThrow(()->new RuntimeException("post not found"));
        comment.setPost(post);
        comment.setUser(user);
        return repository.save(comment);
    }

    public Comment editComment(int userId,int postId,int commentId,Comment comment){
        try {
            User user=userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
            Post post=postRepository.findById(postId).orElseThrow(()->new RuntimeException("post not found"));
            Comment comment1=repository.findById(commentId).orElseThrow(()->new RuntimeException("comment not found"));
            if(comment1.getUser().getId()!=userId){
                throw new CustomException.UnauthorizedException("Unauthorized edition ");
            }

            if (comment1 == null) {
                throw new CustomException.InvalidRequestException("Comment not found");
            }
            comment1.setComment(comment.getComment());
            comment1.setUser(user);
            comment1.setPost(post);
            return repository.save(comment1);
        }catch (EntityNotFoundException e){
            log.warn("Attempt to edit non-existing comment");
            throw e;
        }
    }
    public void deleteComment(int userId,int postId,int commentId){
        try {
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            Comment comment = repository.findById(commentId).orElseThrow(() -> new RuntimeException("comment not found"));
            Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("post not found"));
            if(comment.getUser().getId()!=userId){
                throw new CustomException.UnauthorizedException("Unauthorized deletion attempt");
            }
            if(comment.getPost().getPostId()!=postId){
                throw new CustomException.InvalidRequestException("comment-post mismatch");
            }
//            boolean contain = post.getComments().contains(comment);
//            if (!(contain && comment.getUser().getId() == userId)) {
////                throw new Exception("User is not the creator");
//            }
            post.getComments().remove(comment);
            repository.deleteById(commentId);
        } catch (EntityNotFoundException e) {
            log.warn("Attempt to delete non-existing comment");
            throw e;
        }
    }
    public Comment getComment(int commentId){
        return repository.findById(commentId).orElseThrow(()->new RuntimeException("comment not found"));
    }

    public List<Comment> getComment(){
        return repository.findAll();
    }
}
