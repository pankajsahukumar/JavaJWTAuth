package com.echoconnect.echoconnect.auth.service.impl;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.Role;
import com.echoconnect.echoconnect.auth.model.dto.request.RoleRequest;
import com.echoconnect.echoconnect.auth.model.dto.response.PermissionResponse;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.auth.model.entity.RoleEntity;
import com.echoconnect.echoconnect.auth.model.mapper.role.RoleEntityToRoleMapper;
import com.echoconnect.echoconnect.auth.model.mapper.role.RoleRequestToRoleEntityMapper;
import com.echoconnect.echoconnect.auth.repository.PermissionRepository;
import com.echoconnect.echoconnect.auth.repository.RoleRepository;
import com.echoconnect.echoconnect.auth.service.RoleService;
import com.echoconnect.echoconnect.common.exception.AlreadyExistException;
import com.echoconnect.echoconnect.common.exception.NotFoundException;
import com.echoconnect.echoconnect.common.model.CustomPage;
import com.echoconnect.echoconnect.common.model.dto.request.CustomPagingRequest;
import com.echoconnect.echoconnect.common.model.mapper.ListEntityToListModelMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final RoleEntityToRoleMapper roleEntityToRoleMapper= RoleEntityToRoleMapper.initialize();
    private final RoleRequestToRoleEntityMapper roleRequestToRoleEntityMapper = RoleRequestToRoleEntityMapper.initialize();

    @Override
    public CustomPage<Role> getAllRole(CustomPagingRequest roleRequest) {
        final Page<RoleEntity> roleEntityPage=roleRepository.findAll(roleRequest.toPageable());
        if(roleEntityPage.getContent().isEmpty())
            throw new NotFoundException("Couldn't find any Role");
        final List<Role> roleDomainModels = ListEntityToListModelMapper.toModelList(
                roleEntityPage.getContent(),
                roleEntityToRoleMapper::map
        );
         return CustomPage.of(roleDomainModels, roleEntityPage);
    }

    @Override
    public Role getRoleById(String permissionId) {
        return null;
    }

    @Override
    public Role createRole(RoleRequest roleRequest) {
        checkForUniqueRole(roleRequest.getName());
        final RoleEntity roleEntityToBeSave =  roleRequestToRoleEntityMapper.mapForSaving(roleRequest);
        final RoleEntity savedRoleEntity=roleRepository.save(roleEntityToBeSave);
        return roleEntityToRoleMapper.map(savedRoleEntity);
    }

    @Override
    public void addPermissionToRole(String roleId, String permissionId) {
        RoleEntity roleEntity=roleRepository.findById(roleId).orElseThrow(() -> new NotFoundException("Role not found with id: " + roleId));

        PermissionEntity permissionEntity=permissionRepository.findById(permissionId).orElseThrow(() -> new NotFoundException("Permission not found with id: " + permissionId));
        if (!roleEntity.getPermissions().contains(permissionEntity)) {
            roleEntity.getPermissions().add(permissionEntity);
            roleRepository.save(roleEntity);
        }

    }

    private void checkForUniqueRole(final String roleName){
        if (roleRepository.existsRoleByName(roleName)) {
            throw new AlreadyExistException("There is another Role with given name: " + roleName);
        }
    }
}
