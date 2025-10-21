package com.echoconnect.echoconnect.auth.model.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


/**
 * Represents a register request as {@link RegisterRequest} with user details
 * including email, password, first name, last name,
 * phone number, roles, and permissions.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionRequest {

    @NotBlank(message = "Permission name can't be blank.")
    @Size(min = 3)
    private String name;

}
