package com.echoconnect.echoconnect.auth.service.impl;


import com.echoconnect.echoconnect.auth.config.TokenConfigurationParameter;
import com.echoconnect.echoconnect.auth.model.Token;
import com.echoconnect.echoconnect.auth.model.enums.TokenClaims;
import com.echoconnect.echoconnect.auth.model.enums.TokenType;
import com.echoconnect.echoconnect.auth.service.InvalidTokenService;
import com.echoconnect.echoconnect.auth.service.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.security.oauth2.jwt.Jwt;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * TokenServiceImpl using HS256 with secret key
 */
@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {

    private final TokenConfigurationParameter tokenConfig;
    private final InvalidTokenService invalidTokenService;

    // Create the HMAC signing key from secret
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(tokenConfig.getSecretKey().getBytes(StandardCharsets.UTF_8));
    }

    // Generate access + refresh token
    public Token generateToken(final Map<String, Object> claims) {
        final long nowMillis = System.currentTimeMillis();
        final Date issuedAt = new Date(nowMillis);

        final Date accessTokenExpiresAt = DateUtils.addMinutes(
                issuedAt, tokenConfig.getAccessTokenExpireMinute()
        );

        String accessToken = Jwts.builder()
                .setHeaderParam("typ", TokenType.BEARER.getValue())
                .setId(UUID.randomUUID().toString())
                .setIssuer(tokenConfig.getIssuer())
                .setIssuedAt(issuedAt)
                .setExpiration(accessTokenExpiresAt)
                .addClaims(claims)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();

        final Date refreshTokenExpiresAt = DateUtils.addDays(
                issuedAt, tokenConfig.getRefreshTokenExpireDay()
        );

        String refreshToken = Jwts.builder()
                .setHeaderParam("typ", TokenType.BEARER.getValue())
                .setId(UUID.randomUUID().toString())
                .setIssuer(tokenConfig.getIssuer())
                .setIssuedAt(issuedAt)
                .setExpiration(refreshTokenExpiresAt)
                .claim(TokenClaims.USER_ID.getValue(), claims.get(TokenClaims.USER_ID.getValue()))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();

        return Token.builder()
                .accessToken(accessToken)
                .accessTokenExpiresAt(accessTokenExpiresAt.toInstant().getEpochSecond())
                .refreshToken(refreshToken)
                .build();
    }

    public Token generateToken(final Map<String, Object> claims, final String refreshToken) {
        // Verify refresh token first
//        String refreshTokenId = getId(refreshToken);
////        invalidTokenService.checkForInvalidityOfToken(refreshTokenId);

        final long nowMillis = System.currentTimeMillis();
        final Date issuedAt = new Date(nowMillis);
        final Date accessTokenExpiresAt = DateUtils.addMinutes(
                issuedAt, tokenConfig.getAccessTokenExpireMinute()
        );

        String accessToken = Jwts.builder()
                .setHeaderParam("typ", TokenType.BEARER.getValue())
                .setId(UUID.randomUUID().toString())
                .setIssuer(tokenConfig.getIssuer())
                .setIssuedAt(issuedAt)
                .setExpiration(accessTokenExpiresAt)
                .addClaims(claims)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();

        return Token.builder()
                .accessToken(accessToken)
                .accessTokenExpiresAt(accessTokenExpiresAt.toInstant().getEpochSecond())
                .refreshToken(refreshToken)
                .build();
    }

    public UsernamePasswordAuthenticationToken getAuthentication(final String token) {
        Claims claims = parseToken(token).getBody();
//        List<String> permissions = ListUtil.to(claims.get(TokenClaims.USER_PERMISSIONS.getValue()), String.class);
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
//        permissions.forEach(p -> authorities.add(new SimpleGrantedAuthority(p)));
         authorities.add(new SimpleGrantedAuthority("admin:create"));
//        List<SimpleGrantedAuthority> authorities = List.of(
//                new SimpleGrantedAuthority("admin:create")
//        );
        Jwt jwt = new Jwt(
                token,
                claims.getIssuedAt().toInstant(),
                claims.getExpiration().toInstant(),
                Map.of("typ", TokenType.BEARER.getValue(), "alg", SignatureAlgorithm.HS256),
                claims
        );
        return UsernamePasswordAuthenticationToken
                .authenticated(jwt, null, authorities);
//        return new JwtAuthenticationToken(jwt, authorities);
    }

    // Validate token signature and expiration
    public void verifyAndValidate(final String jwt) {
        parseToken(jwt);
    }

    @Override
    public void verifyAndValidate(final Set<String> jwts) {
        jwts.forEach(this::verifyAndValidate);
    }

    // Helper methods
    public Jws<Claims> getClaims(final String jwt) {
        return parseToken(jwt);
    }

    public Claims getPayload(final String jwt) {
        return parseToken(jwt).getBody();
    }

    public String getId(final String jwt) {
        return parseToken(jwt).getBody().getId();
    }

    private Jws<Claims> parseToken(final String jwt) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(jwt);
    }
}
