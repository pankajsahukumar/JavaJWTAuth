package com.echoconnect.echoconnect.auth.service;

import com.echoconnect.echoconnect.auth.model.Token;
import com.echoconnect.echoconnect.auth.model.dto.request.LoginRequest;

public interface LoginService {
    Token login(final LoginRequest loginRequest);
}
