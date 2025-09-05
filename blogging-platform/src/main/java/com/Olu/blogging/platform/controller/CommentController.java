package com.Olu.blogging.platform.controller;

import com.Olu.blogging.platform.model.Comment;
import com.Olu.blogging.platform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {
    @Autowired
    private CommentService service;
    @PostMapping("/create/{userId}/{postId}")
    public ResponseEntity<Comment> createComment(@PathVariable int userId,@PathVariable int postId,@RequestBody Comment comment){
       return new ResponseEntity<>(service.createComment(userId,postId,comment), HttpStatus.CREATED);
    }
    @PutMapping("/edit/{userId}/{postId}/{commentId}")
    public ResponseEntity<Comment> editComment(@PathVariable int userId,@PathVariable int postId,@PathVariable int commentId,@RequestBody Comment comment){
        return new ResponseEntity<>(service.editComment(userId,postId,commentId,comment),HttpStatus.OK);
    }
    @DeleteMapping("/delete/{userId}/{postId}/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable int userId,@PathVariable int postId,@PathVariable int commentId)throws Exception{
        service.deleteComment(userId,postId,commentId);
        return new  ResponseEntity<>("deleted",HttpStatus.OK);
    }

    @GetMapping("/comment/{commentId}")
    public ResponseEntity<Comment> getComment(@PathVariable int commentId){
        return ResponseEntity.ok(service.getComment(commentId));
    }

    @GetMapping("/comments")
    public ResponseEntity<List<Comment>> getComment(){
        return new ResponseEntity<>(service.getComment(),HttpStatus.OK);
    }
}
