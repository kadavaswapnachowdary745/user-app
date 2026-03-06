package com.example.userapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.userapp.model.User;
import com.example.userapp.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public User register(User user){
        return repo.save(user);
    }

    public User login(String email, String password){

        User user = repo.findByEmail(email);

        if(user != null && user.getPassword().equals(password)){
            return user;
        }

        return null;
    }

    public List<User> getAllUsers(){
        return repo.findAll();
    }

}