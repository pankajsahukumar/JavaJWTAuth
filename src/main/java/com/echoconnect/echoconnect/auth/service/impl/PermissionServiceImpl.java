package com.echoconnect.echoconnect.auth.service.impl;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.auth.model.mapper.ListPermissionEntityToListPermissionMapper;
import com.echoconnect.echoconnect.auth.model.mapper.PermissionEntityToPermissionMapper;
import com.echoconnect.echoconnect.auth.repository.PermissionRepository;
import com.echoconnect.echoconnect.auth.service.PermissionService;
import com.echoconnect.echoconnect.common.exception.NotFoundException;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    PermissionRepository permissionRepository;

    private final PermissionEntityToPermissionMapper permissionEntityToPermissionMapper = PermissionEntityToPermissionMapper.initialize();

    private final ListPermissionEntityToListPermissionMapper listPermissionEntityToListPermissionMapper =
            ListPermissionEntityToListPermissionMapper.initialize();

    @Override
    public CustomPage<Permission> getAllPermission(CustomPagingRequest permissionPagingRequest) {
        final Page<PermissionEntity> permissionEntityPage = permissionRepository.findAll(permissionPagingRequest.toPageable());

        if (permissionEntityPage.getContent().isEmpty()) {
            throw new NotFoundException("Couldn't find any Permission");
        }

        final List<Permission> permissionDomainModels = listPermissionEntityToListPermissionMapper
                .toPermissionList(permissionEntityPage.getContent());

        return CustomPage.of(permissionDomainModels, permissionEntityPage);
    }


    @Override
    public Permission getPermissionById(String permissionId) {

        final PermissionEntity permissionEntityFromDB = permissionRepository
                .findById(permissionId)
                .orElseThrow(() -> new NotFoundException("With given Permission = " + permissionId));

        return permissionEntityToPermissionMapper.map(permissionEntityFromDB);
    }
}
