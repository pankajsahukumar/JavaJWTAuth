package com.echoconnect.echoconnect.auth.service;

import java.util.Set;

public interface InvalidTokenService {
    void invalidateTokens(Set<String> tokenIds);
    void checkForInvalidityOfToken(String tokenId);
}
