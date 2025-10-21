package com.echoconnect.echoconnect.auth.model.mapper;

import com.echoconnect.echoconnect.auth.model.dto.request.PermissionRequest;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PermissionCreateToPermissionEntityMapper extends BaseMapper<PermissionRequest, PermissionEntity> {

    @Named("mapForSaving")
    default PermissionEntity mapForSaving(PermissionRequest permissionRequest) {
        return PermissionEntity.builder()
                .name(permissionRequest.getName())
                .build();
    }

    /**
     * Initializes and returns an instance of ProductCreateRequestToProductEntityMapper.
     *
     * @return Initialized ProductCreateRequestToProductEntityMapper instance.
     */
    static PermissionCreateToPermissionEntityMapper initialize() {
        return Mappers.getMapper(PermissionCreateToPermissionEntityMapper.class);
    }

}