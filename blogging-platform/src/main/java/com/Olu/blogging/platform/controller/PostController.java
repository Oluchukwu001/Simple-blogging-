package com.Olu.blogging.platform.controller;

import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PostController {
    @Autowired
    private PostService service;

    @PostMapping("/Post/{userId}")
    public ResponseEntity<Post> createPost(@RequestBody Post post, @PathVariable int userId) throws Exception {
       return ResponseEntity.ok( service.createPost(userId,post));
    }
    @PutMapping("/edit/{userId}/{postId}")
    public ResponseEntity<Post> editPost(@PathVariable int userId,@PathVariable int postId,@RequestBody Post post){
        return ResponseEntity.ok(service.editPost(userId,postId,post));
    }
    @DeleteMapping("delete/{userId}/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable int userId,@PathVariable int postId) throws Exception {
        service.deletePost(userId, postId);
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<Post> getPost(@PathVariable int postId){
        return ResponseEntity.ok(service.getPost(postId));
    }

    @GetMapping("/posts")
    public ResponseEntity<List<Post>> posts(){
        return ResponseEntity.ok(service.allPost());
    }

}
