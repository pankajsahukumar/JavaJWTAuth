package com.echoconnect.echoconnect.auth.service.impl;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.auth.model.mapper.PermissionCreateToPermissionEntityMapper;
import com.echoconnect.echoconnect.auth.model.mapper.PermissionEntityToPermissionMapper;
import com.echoconnect.echoconnect.auth.repository.PermissionRepository;
import com.echoconnect.echoconnect.auth.service.PermissionCreateService;
import com.echoconnect.echoconnect.common.exception.AlreadyExistException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PermissionCreateServiceImpl implements PermissionCreateService {
    private final PermissionRepository permissionRepository;
    private final PermissionCreateToPermissionEntityMapper permissionCreateToPermissionEntityMapper= PermissionCreateToPermissionEntityMapper.initialize();
    private final PermissionEntityToPermissionMapper permissionEntityToPermissionMapper =PermissionEntityToPermissionMapper.initialize();
    @Override
    public Permission createPermission(PermissionRequest permissionRequest) {
        checkUniquenessPermissionName(permissionRequest.getName());
        final PermissionEntity permissionEntityToBeSave = permissionCreateToPermissionEntityMapper.mapForSaving(permissionRequest);

        PermissionEntity savedPermissionEntity = permissionRepository.save(permissionEntityToBeSave);

        return permissionEntityToPermissionMapper.map(savedPermissionEntity);
    }


    private void checkUniquenessPermissionName(final String permissionName) {
        if (permissionRepository.existsPermissionByName(permissionName)) {
            throw new AlreadyExistException("There is another Permission with given name: " + permissionName);
        }
    }
}
