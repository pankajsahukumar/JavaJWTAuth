package com.echoconnect.echoconnect.auth.service.impl;

import com.echoconnect.echoconnect.auth.model.Token;
import com.echoconnect.echoconnect.auth.model.dto.request.TokenRefreshRequest;
import com.echoconnect.echoconnect.auth.model.entity.UserEntity;
import com.echoconnect.echoconnect.auth.model.enums.TokenClaims;
import com.echoconnect.echoconnect.auth.repository.UserRepository;
import com.echoconnect.echoconnect.auth.service.RefreshTokenService;
import com.echoconnect.echoconnect.auth.service.TokenService;
import com.echoconnect.echoconnect.common.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {
    private final UserRepository userRepository;
    private final TokenService tokenService;

    @Override
    public Token refreshToken(TokenRefreshRequest tokenRefreshRequest) {
        tokenService.verifyAndValidate(tokenRefreshRequest.getRefreshToken());
        final String userId = tokenService
                .getPayload(tokenRefreshRequest.getRefreshToken())
                .get(TokenClaims.USER_ID.getValue())
                .toString();
       final UserEntity userEntityFromDB= userRepository.findById(userId).orElseThrow(NotFoundException::new);
        return tokenService.generateToken(userEntityFromDB.getClaims(),tokenRefreshRequest.getRefreshToken());
    }
}
