package com.echoconnect.echoconnect.auth.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Enum representing various configuration parameters as {@link ConfigurationParameter}.
 * Each enum constant holds a default value for the corresponding configuration parameter.
 */
@Getter
@RequiredArgsConstructor
public enum ConfigurationParameter {

    ISSUER("ISSUER"),

    AUTH_ACCESS_TOKEN_EXPIRE_MINUTE("30"),
    AUTH_REFRESH_TOKEN_EXPIRE_DAY("1"),
    AUTH_SECRET_KEY("5367566859703373367639792F423F452848284D6251655468576D5A71347437");
    private final String defaultValue;

}