package com.echoconnect.echoconnect.common.exception;

import java.io.Serial;

public class AlreadyExistException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -6226206922525682121L;

    private static final String DEFAULT_MESSAGE = """
            Data not found!
            """;

    /**
     * Constructs a new {@link AlreadyExistException} with the default message.
     */
    public AlreadyExistException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Constructs a new {@link AlreadyExistException} with the default message and an additional message.
     *
     * @param message the additional message to include.
     */
    public AlreadyExistException(final String message) {
        super(message);
    }

}

