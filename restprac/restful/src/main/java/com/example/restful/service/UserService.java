package com.example.restful.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.restful.model.User;

@Service
public class UserService {
    public List<User> users = new ArrayList<>();
    User u1 = new User(1,"Elena","elena@gmail.com");
    User u2 = new User(2,"Jeremy","jeremy@gmail.com");

    public UserService(){
        users.add(u1);
        users.add(u2);
    }

    public List<User> getAllUsers(){
        return users;
    }

    public User getUserById(int id){
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    public User addUser(User user){
        users.add(user);
        return user;
    }

    public User updateUser(int id, User updatedUser){
        User user = getUserById(id);
        if(user != null){
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
        }

        return user;
    }

    public boolean deleteUser(int id){
        return users.removeIf(u-> u.getId() == id);
    }

    
}