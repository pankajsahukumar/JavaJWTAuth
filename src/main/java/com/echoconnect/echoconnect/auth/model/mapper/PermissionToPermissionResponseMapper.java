package com.echoconnect.echoconnect.auth.model.mapper;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.dto.response.PermissionResponse;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PermissionToPermissionResponseMapper extends BaseMapper<Permission, PermissionResponse> {

    @Override
    PermissionResponse map(Permission source);

    @InheritInverseConfiguration
    Permission mapReverse(PermissionResponse source);

    static PermissionToPermissionResponseMapper initialize() {
        return Mappers.getMapper(PermissionToPermissionResponseMapper.class);
    }

}