package com.echoconnect.echoconnect.auth.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionAddToRoleRequest {
        @NotBlank(message = "Permission Id can't be blank.")
        private String permissionId;

}
