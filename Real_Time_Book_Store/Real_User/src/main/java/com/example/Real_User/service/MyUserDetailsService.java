package com.example.Real_User.service;

import com.example.Real_User.Configuration.UserPrincipal;
import com.example.Real_User.dao.UserRepo;
import com.example.Real_User.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users=userRepo.getUserByUsername(username);
        if (users==null){
            throw  new RuntimeException("User not found");
        }
        return new UserPrincipal(users);
    }
}
