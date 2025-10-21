package com.echoconnect.echoconnect.auth.service;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;

public interface PermissionCreateService {
    Permission createPermission(PermissionRequest permissionRequest);
}
