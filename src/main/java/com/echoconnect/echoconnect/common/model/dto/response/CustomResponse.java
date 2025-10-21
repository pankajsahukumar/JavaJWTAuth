package com.echoconnect.echoconnect.common.model.dto.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

/**
 * Represents a generic response object named {@link CustomResponse<T>} with standardized fields.
 *
 * @param <T> Type of the response payload.
 */
@Getter
@Builder
public class CustomResponse<T> {

    @Builder.Default
    private LocalDateTime time = LocalDateTime.now();

    private int statusCode;

    private Boolean isSuccess;
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T response;

    /**
     * Default successful response with HTTP OK status and success indicator set to true.
     */
    public static final CustomResponse<Void> SUCCESS = CustomResponse.<Void>builder()
            .statusCode(HttpStatus.OK.value())
            .isSuccess(true)
            .build();

    /**
     * Creates a successful response with the provided payload and HTTP OK status.
     *
     * @param <T>      Type of the response payload.
     * @param response Response payload.
     * @return CustomResponse instance with success status, HTTP OK, and the provided payload.
     */
    public static <T> CustomResponse<T> successOf(final T response) {
        return CustomResponse.<T>builder()
                .statusCode(HttpStatus.OK.value())
                .isSuccess(true)
                .response(response)
                .build();
    }

    /**
     * Creates a response for a successful creation (HTTP 201).
     *
     * @param <T>      Type of the response payload.
     * @param response Created resource or confirmation object.
     * @return CustomResponse with status 201 CREATED.
     */
    public static <T> CustomResponse<T> createdOf(final T response) {
        return CustomResponse.<T>builder()
                .statusCode(HttpStatus.CREATED.value())
                .isSuccess(true)
                .message("Resource created successfully.")
                .response(response)
                .build();
    }


    public static <T> CustomResponse<T> updateOf(final T response){
        return CustomResponse.<T>builder()
                .statusCode(HttpStatus.OK.value())
                .isSuccess(true)
                .message("Resource Created Successfully")
                .response(response).build();
    }

    /**
     * Creates a response for a successful deletion (HTTP 200 or 204).
     *
     * @param <T>      Type of the response payload (optional, can be null).
     * @param response Deletion confirmation or null.
     * @return CustomResponse with status 200 OK.
     */
    public static <T> CustomResponse<T> deletedOf(final T response) {
        return CustomResponse.<T>builder()
                .statusCode(HttpStatus.OK.value())
                .isSuccess(true)
                .message("Resource deleted successfully.")
                .response(response)
                .build();
    }


    /**
     * Creates a standardized error response.
     *
     * @param status  HTTP status to use.
     * @param message Description of the error.
     * @return CustomResponse with failure status.
     */
    public static CustomResponse<Void> errorOf(HttpStatus status, String message) {
        return CustomResponse.<Void>builder()
                .statusCode(status.value())
                .isSuccess(false)
                .message(message)
                .build();
    }

}