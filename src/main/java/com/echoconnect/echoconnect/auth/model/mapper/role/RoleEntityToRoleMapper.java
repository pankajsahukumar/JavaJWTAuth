package com.echoconnect.echoconnect.auth.model.mapper.role;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.Role;
import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.auth.model.dto.response.PermissionResponse;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.auth.model.entity.RoleEntity;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface RoleEntityToRoleMapper extends BaseMapper<RoleEntity, Role> {


    @Override
    Role map(RoleEntity source);

    @InheritInverseConfiguration
    RoleEntity mapReverse(Role source);

    static RoleEntityToRoleMapper initialize() {
        return Mappers.getMapper(RoleEntityToRoleMapper.class);
    }

}