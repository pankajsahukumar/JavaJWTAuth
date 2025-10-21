package com.echoconnect.echoconnect.repository;

import com.echoconnect.echoconnect.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository2 extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
}