package com.echoconnect.echoconnect.service.impl;

import com.echoconnect.echoconnect.model.User;
import com.echoconnect.echoconnect.repository.UserRepository2;
import com.echoconnect.echoconnect.service.UserService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository2 userRepository2;
    public UserServiceImpl(UserRepository2 userRepository2){
        this.userRepository2 = userRepository2;
    }

    public List<User> getAllUsers(){
       return this.userRepository2.findAll();
    }

    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository2.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
