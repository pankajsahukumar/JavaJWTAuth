package com.echoconnect.echoconnect.common.exception;

import java.io.Serial;

public class RequestValidationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -6226206922525682121L;

    private static final String DEFAULT_MESSAGE = """
            Request is not valid!""";

    /**
     * Constructs a new {@link RequestValidationException} with the default message.
     */
    public RequestValidationException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Constructs a new {@link CustomAccessDeniedException} with the default message and an additional message.
     *
     * @param message the additional message to include.
     */
    public RequestValidationException(final String message) {
        super(message);
    }

}

