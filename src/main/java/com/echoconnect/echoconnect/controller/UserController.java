package com.echoconnect.echoconnect.controller;

import com.echoconnect.echoconnect.model.Organization;
import com.echoconnect.echoconnect.model.User;
import com.echoconnect.echoconnect.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    @GetMapping("/test")
    public User getUser() {
        return userService.loadUserByUsername("pankaj");
    }
}
