package com.Olu.blogging.platform.service;

import com.Olu.blogging.platform.model.Comment;
import com.Olu.blogging.platform.model.Like;
import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import com.Olu.blogging.platform.repository.CommentRepository;
import com.Olu.blogging.platform.repository.LikeRepository;
import com.Olu.blogging.platform.repository.PostRepository;
import com.Olu.blogging.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    @Autowired
    private PostRepository postRepo;
    @Autowired
    private CommentRepository commentRepo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private LikeRepository repository;

    public String  likeForPost(int userId,int postId){
        User user=userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        Post post =postRepo.findById(postId).orElseThrow(()->new RuntimeException("post not found"));
        if(repository.existsByUserAndPost(user,post)){
            return "Already liked this post";
        }
        Like like=new Like();
        like.setPost(post);
        like.setUser(user);
        repository.save(like);
        return "Post liked ";
    }


    public String unLikeAPost(int userId,int postId){
        User user=userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        Post post =postRepo.findById(postId).orElseThrow(()->new RuntimeException("post not found"));
        if(!repository.existsByUserAndPost(user,post)){
            return "post not liked";
        }
        repository.deleteByUserAndPost(user,post);
        return "post unliked";
    }



    public String LikeForComment(int userId,int commentId){
        User user=userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        Comment comment =commentRepo.findById(commentId).orElseThrow(()->new RuntimeException("comment not found"));
        if(repository.existsByUserAndComment(user,comment)){
            return "Already liked this post";
        }
        Like like =new Like();
        like.setUser(user);
        like.setComment(comment);
        repository.save(like);
        return "Comment liked";
    }

    public String unLikeComment(int userId,int commentId){
        User user=userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
        Comment comment =commentRepo.findById(commentId).orElseThrow(()->new RuntimeException("comment not found"));
        if(!repository.existsByUserAndComment(user,comment)){
            return "comment not like earlier";
        }
        repository.deleteByUserAndComment(user,comment);
        return "comment unliked";

    }
}
