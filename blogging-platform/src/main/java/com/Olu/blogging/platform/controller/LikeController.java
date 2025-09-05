package com.Olu.blogging.platform.controller;

import com.Olu.blogging.platform.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LikeController {
    @Autowired
    private LikeService likeService;
    @PostMapping("/postlike/{userId}/{postId}")
    public ResponseEntity<?> createPostLike(@PathVariable int userId,@PathVariable int postId){
       return ResponseEntity.ok(likeService.likeForPost(userId,postId));
    }
    @DeleteMapping("/postlike/{userId}/{postId}")
    public ResponseEntity<?> unlikePost(@PathVariable int userId,@PathVariable int postId){
       return ResponseEntity.ok(likeService.unLikeAPost(userId,postId));
    }

    @PostMapping("commentlike/{userId}/{commentId}")
    public ResponseEntity<?> likeComment(@PathVariable int userId,@PathVariable int commentId){
       return ResponseEntity.ok(likeService.LikeForComment(userId, commentId));
    }
    @DeleteMapping("commentlike/{userId}/{commentId}")
    public ResponseEntity<?> unlikeComment(@PathVariable int userId,@PathVariable int commentId){
       return ResponseEntity.ok(likeService.unLikeComment(userId, commentId));
    }




}
