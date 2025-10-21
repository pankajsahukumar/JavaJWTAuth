package com.echoconnect.echoconnect.service;

import com.echoconnect.echoconnect.model.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User loadUserByUsername(String username);
}
