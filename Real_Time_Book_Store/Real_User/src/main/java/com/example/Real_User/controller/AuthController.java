package com.example.Real_User.controller;

import com.example.Real_User.Configuration.JwtUtil;
import com.example.Real_User.dao.UserRepo;
import com.example.Real_User.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRepo userRepo;

    @PostMapping("/register")
    public String register(@RequestBody Users users){
        Users found=new Users();
        found.setUsername(users.getUsername());
        found.setPassword(passwordEncoder.encode(users.getPassword()));

        userRepo.save(found);
        return "user registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody Users users){
        Authentication authentication=authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(),users.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtUtil.generateToken(users.getUsername());
        }
        throw new RuntimeException("Invalid Login");
    }
}
