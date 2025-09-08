package com.example.FullProjectUsers.config;

import com.example.FullProjectUsers.dao.UserRepository;
import com.example.FullProjectUsers.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user=userRepo.getUserByUsername(username);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        return new UserPrincipal(user);
    }
}

