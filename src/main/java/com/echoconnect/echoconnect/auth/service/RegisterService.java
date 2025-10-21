package com.echoconnect.echoconnect.auth.service;


import com.echoconnect.echoconnect.auth.model.User;
import com.echoconnect.echoconnect.auth.model.dto.request.RegisterRequest;

/**
 * Service interface named {@link RegisterService} for user registration operations.
 */
public interface RegisterService {

    /**
     * Registers a new user based on the provided registration request.
     *
     * @param registerRequest The registration request containing user details.
     * @return The registered user entity.
     */
    User registerUser(final RegisterRequest registerRequest);
}