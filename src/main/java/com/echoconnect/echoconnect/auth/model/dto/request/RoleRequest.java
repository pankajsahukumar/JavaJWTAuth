package com.echoconnect.echoconnect.auth.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleRequest {

    @NotBlank(message = "Role Name can't be blank.")
    @Size(min = 3)
    private String Name;

    @NotBlank(message = "Role Display Name can't be blank.")
    @Size(min = 3)
    private String displayName;

    private String description;

    @Builder.Default
    private String guardName="web";
}
