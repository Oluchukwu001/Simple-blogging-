package com.Olu.blogging.platform.controller;

import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import com.Olu.blogging.platform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService service;
    @PostMapping("/create")
    public ResponseEntity< User> createUser(@RequestBody User user) throws Exception {
        return new  ResponseEntity<>(service.createUser(user), HttpStatus.CREATED);
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id){
        return new ResponseEntity<>(service.getUser(id),HttpStatus.OK);
    }
    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers(){
        return ResponseEntity.ok(service.getAllUsers());
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<User> editUser(@PathVariable int id,@RequestBody User user){
        return new ResponseEntity<>(service.editUser(id, user),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id){
        service.deleteUser(id);
        return new ResponseEntity<>("deleted",HttpStatus.OK);
    }


}
