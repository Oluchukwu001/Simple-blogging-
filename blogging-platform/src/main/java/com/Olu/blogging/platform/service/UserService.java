package com.Olu.blogging.platform.service;

import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import com.Olu.blogging.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository repo;
    public User createUser(User user)throws Exception{
        if(!(user.getPassword().length()>=8 && user.getAge()>17)){
            throw new Exception("The password must e at east 8 characters and user age must be at least 18");
        }
        return repo.save(user);
    }

    public User getUser(int id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }
    public List<User> getAllUsers(){
        return repo.findAll();
    }
    public User saveUser(User user){
        return repo.save(user);
    }
    public User editUser(int id,User user){
        User user1=repo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        user1.setAge(user.getAge());
        user1.setName(user.getName());


        return saveUser(user1);
    }
    public User editUserName(int id,User user){
        User user1=repo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        user1.setName(user.getName());
        return repo.save(user1);
    }
    public void  deleteUser(int id){
         repo.deleteById(id);
    }
    public boolean userExists(int id){
        return repo.existsById(id);
    }


}
