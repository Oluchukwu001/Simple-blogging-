package com.Olu.blogging.platform.service;

import com.Olu.blogging.platform.CustomException;
import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import com.Olu.blogging.platform.repository.PostRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private static final Logger log = LoggerFactory.getLogger(PostService.class);
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserService userService;

    public Post createPost(int userId,Post post)throws Exception{
        if(!userService.userExists(userId)){
            throw new Exception("User doesn't exist");
        }
        User user=userService.getUser(userId);
        post.setUser(user);
        return postRepository.save(post);
    }
    public Post editPost(int userId,int postId,Post post){
        try {
            Post post1 = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
            if(post1.getId()!=userId){
                throw new CustomException.UnauthorizedException("Unauthorized deletion");
            }
            User user = userService.getUser(userId);
            post1.setPost(post.getPost());
            post1.setTitle(post.getTitle());
            post1.setUser(user);
            return postRepository.save(post1);
        }
        catch (EntityNotFoundException e){
            log.warn("Attempt to edit an existing post");
            throw e;
        }
    }
    public void deletePost(int userId,int postId) throws Exception{
       Post post=postRepository.findById(postId).orElseThrow(()->new RuntimeException("post not found"));
       if(post.getId()!=userId){
           throw new CustomException.UnauthorizedException("Unauthorised post deletion");
       }
        if(!(postRepository.existsById(postId) || userService.getUser(userId).getId()==post.getId())){
            throw new Exception("Post doesn't exist");
        }
        if((postRepository.existsById(postId) && userService.getUser(userId).getId()==post.getId())) {
            postRepository.deleteById(postId);
        }
    }

    public Post getPost(int postId){
        return postRepository.findById(postId).orElseThrow(()->new RuntimeException("Post doesn't exist"));
    }

    public List<Post> allPost(){
        return postRepository.findAll();
    }

}
