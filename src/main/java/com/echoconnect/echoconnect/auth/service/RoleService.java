package com.echoconnect.echoconnect.auth.service;

import com.echoconnect.echoconnect.auth.model.Role;
import com.echoconnect.echoconnect.auth.model.dto.request.RoleRequest;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;

public interface RoleService {

    CustomPage<Role> getAllRole(final CustomPagingRequest roleRequest);
    Role getRoleById(String roleId);
    Role createRole(final RoleRequest roleRequest);

    void addPermissionToRole(String roleId,String permissionId);

}
