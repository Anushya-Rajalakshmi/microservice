package com.example.Ekart_User.service;

import com.example.Ekart_User.configuration.UserPrincipal;
import com.example.Ekart_User.dao.UserRepo;
import com.example.Ekart_User.model.Users;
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
        Users user=userRepo.getUserByUsername(username);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        return new UserPrincipal(user);
    }
}
