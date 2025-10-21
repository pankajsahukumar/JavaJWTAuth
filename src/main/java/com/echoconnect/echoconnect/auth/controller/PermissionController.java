package com.echoconnect.echoconnect.auth.controller;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.auth.model.dto.response.PermissionResponse;
import com.echoconnect.echoconnect.auth.model.mapper.ListPermissionEntityToListPermissionMapper;
import com.echoconnect.echoconnect.auth.model.mapper.PermissionToPermissionResponseMapper;
import com.echoconnect.echoconnect.auth.service.PermissionCreateService;
import com.echoconnect.echoconnect.auth.service.PermissionService;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;
import com.echoconnect.echoconnect.common.model.dto.response.CustomPagingResponse;
import com.echoconnect.echoconnect.common.model.dto.response.CustomResponse;
import com.echoconnect.echoconnect.common.model.mapper.CustomPageToCustomPagingResponseMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.hibernate.validator.constraints.UUID;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin/permissions")
@AllArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;
    private final PermissionCreateService permissionCreateService;

    private final PermissionToPermissionResponseMapper permissionToPermissionResponseMapper =
            PermissionToPermissionResponseMapper.initialize();

    @GetMapping
    public CustomResponse<CustomPagingResponse<PermissionResponse>> getPermissions(
            @RequestBody @Valid final CustomPagingRequest permissionPagingRequest) {

        final CustomPage<Permission> permissionPage = permissionService.getAllPermission(permissionPagingRequest);

        CustomPagingResponse<PermissionResponse> response =
                CustomPageToCustomPagingResponseMapper.toPagingResponse(
                        permissionPage,
                        permissionToPermissionResponseMapper::map
                );

        return CustomResponse.successOf(response);
    }

    /**
     * Retrieves a permission by its ID.
     *
     * @param permissionId the ID of the permission to retrieve
     * @return a CustomResponse containing the permission details
     */
    @GetMapping("/{permissionId}")
    public CustomResponse<PermissionResponse> getPermissionById(@PathVariable @UUID final String permissionId) {

        final Permission permission = permissionService.getPermissionById(permissionId);

        final PermissionResponse permissionResponse = permissionToPermissionResponseMapper.map(permission);

        return CustomResponse.successOf(permissionResponse);

    }


    @PostMapping
    public CustomResponse<String> createPermission(@RequestBody @Valid final PermissionRequest permissionRequest) {

        final Permission permission = permissionCreateService
                .createPermission(permissionRequest);

        return CustomResponse.createdOf(permission.getId());
    }
}
