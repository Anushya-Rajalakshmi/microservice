package com.example.Real_User.controller;

import com.example.Real_User.dao.UserRepo;
import com.example.Real_User.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class UserControllerrr {

    @Autowired
    UserRepo userRepo;

    @GetMapping("/{userid}")
    public Optional<Users> getUserByid(@PathVariable("userid") int userid){
        return userRepo.findById(userid);
    }
}
