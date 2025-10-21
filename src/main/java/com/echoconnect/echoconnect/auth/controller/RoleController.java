package com.echoconnect.echoconnect.auth.controller;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.Role;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionAddToRoleRequest;
import com.echoconnect.echoconnect.auth.model.dto.request.RoleRequest;
import com.echoconnect.echoconnect.auth.model.dto.response.PermissionResponse;
import com.echoconnect.echoconnect.auth.model.dto.response.RoleResponse;
import com.echoconnect.echoconnect.auth.model.mapper.role.RoleToRoleResponseMapper;
import com.echoconnect.echoconnect.auth.service.RoleService;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;
import com.echoconnect.echoconnect.common.model.dto.response.CustomPagingResponse;
import com.echoconnect.echoconnect.common.model.dto.response.CustomResponse;
import com.echoconnect.echoconnect.common.model.mapper.CustomPageToCustomPagingResponseMapper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/admin/roles")
public class RoleController {
    private final RoleService roleService;
    private final RoleToRoleResponseMapper roleToRoleResponseMapper =RoleToRoleResponseMapper.initialize();

    @GetMapping
    CustomResponse<CustomPagingResponse<RoleResponse>> getAllRole(@RequestBody @Valid final CustomPagingRequest rolePagingRequest){
        final CustomPage<Role> rolePage =roleService.getAllRole(rolePagingRequest);

        CustomPagingResponse<RoleResponse> response =
                CustomPageToCustomPagingResponseMapper.toPagingResponse(
                        rolePage,
                        roleToRoleResponseMapper::map
                );

        return CustomResponse.successOf(response);
    }

    @PostMapping
    CustomResponse<String> createRole(@RequestBody @Valid final RoleRequest roleRequest){
       Role role= roleService.createRole(roleRequest);
       return CustomResponse.createdOf(role.getId());
    }

    @PostMapping("/{roleId}/permissions/add")
    public CustomResponse<Void> addPermissionToRole(@PathVariable String roleId,@RequestBody @Valid final PermissionAddToRoleRequest permissionAddToRoleRequest) {
        roleService.addPermissionToRole(roleId, permissionAddToRoleRequest.getPermissionId());
        return CustomResponse.SUCCESS;
    }
}
