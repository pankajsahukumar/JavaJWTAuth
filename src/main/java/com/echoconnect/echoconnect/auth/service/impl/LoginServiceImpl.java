package com.echoconnect.echoconnect.auth.service.impl;

import com.echoconnect.echoconnect.auth.model.Token;
import com.echoconnect.echoconnect.auth.model.dto.request.LoginRequest;
import com.echoconnect.echoconnect.auth.model.entity.UserEntity;
import com.echoconnect.echoconnect.auth.repository.UserRepository;
import com.echoconnect.echoconnect.auth.service.LoginService;
import com.echoconnect.echoconnect.auth.service.TokenService;
import com.echoconnect.echoconnect.common.exception.NotFoundException;
import com.echoconnect.echoconnect.common.exception.RequestValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service implementation named {@link LoginServiceImpl} for handling user login operations.
 */
@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    /**
     * Performs user login based on the provided login request.
     *
     * @param loginRequest The login request containing user credentials.
     * @return The token representing the user's session.
     */
    @Override
    public Token login(LoginRequest loginRequest) {

        final UserEntity userEntityFromDB = userRepository
                .findUserEntityByEmail(loginRequest.getEmail())
                .orElseThrow(
                        () -> new NotFoundException(loginRequest.getEmail())
                );
        if (Boolean.FALSE.equals(passwordEncoder.matches(
                loginRequest.getPassword(), userEntityFromDB.getPassword()))) {
            throw new RequestValidationException();
        }

        return tokenService.generateToken(userEntityFromDB.getClaims());
    }

}