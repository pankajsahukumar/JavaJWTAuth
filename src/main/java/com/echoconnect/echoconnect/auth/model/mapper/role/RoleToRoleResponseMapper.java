package com.echoconnect.echoconnect.auth.model.mapper.role;


import com.echoconnect.echoconnect.auth.model.Role;
import com.echoconnect.echoconnect.auth.model.dto.response.RoleResponse;
import com.echoconnect.echoconnect.auth.model.entity.RoleEntity;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RoleToRoleResponseMapper extends BaseMapper<Role, RoleResponse> {


    @Override
    RoleResponse map(Role source);

    @InheritInverseConfiguration
    Role mapReverse(RoleResponse source);

    static RoleToRoleResponseMapper initialize() {
        return Mappers.getMapper(RoleToRoleResponseMapper.class);
    }

}