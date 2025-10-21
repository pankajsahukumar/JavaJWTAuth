package com.echoconnect.echoconnect.common.exception;



import java.io.Serial;

public class CustomAccessDeniedException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -6226206922525682121L;

    private static final String DEFAULT_MESSAGE = """
            Unauthorized (Invalid AuthToken)
            """;

    /**
     * Constructs a new {@link CustomAccessDeniedException} with the default message.
     */
    public CustomAccessDeniedException() {
        super(DEFAULT_MESSAGE);
    }

    /**
     * Constructs a new {@link CustomAccessDeniedException} with the default message and an additional message.
     *
     * @param message the additional message to include.
     */
    public CustomAccessDeniedException(final String message) {
        super(message);
    }

}
