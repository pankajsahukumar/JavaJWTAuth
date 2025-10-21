package com.echoconnect.echoconnect.auth.exception;

import java.io.Serial;

public class PasswordNotValidException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -6226206922525682121L;

    private static final String DEFAULT_MESSAGE = """
            User not found!
            """;

    /**
     * Constructs a new {@link UserNotFoundException} with the default message.
     */
    public PasswordNotValidException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Constructs a new {@link UserNotFoundException} with the default message and an additional message.
     *
     * @param message the additional message to include.
     */
    public PasswordNotValidException(final String message) {
        super(DEFAULT_MESSAGE + " " + message);
    }

}