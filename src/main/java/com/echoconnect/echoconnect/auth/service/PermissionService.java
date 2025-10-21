package com.echoconnect.echoconnect.auth.service;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;


public interface PermissionService {
    CustomPage<Permission> getAllPermission(final CustomPagingRequest permissionPagingRequest);
    Permission getPermissionById(String permissionId);
}
