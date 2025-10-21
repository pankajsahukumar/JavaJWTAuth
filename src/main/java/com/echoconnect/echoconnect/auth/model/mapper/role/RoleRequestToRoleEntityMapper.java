package com.echoconnect.echoconnect.auth.model.mapper.role;

import com.echoconnect.echoconnect.auth.model.dto.request.RoleRequest;
import com.echoconnect.echoconnect.auth.model.entity.RoleEntity;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RoleRequestToRoleEntityMapper extends BaseMapper<RoleRequest, RoleEntity> {

    @Named("mapForSaving")
    default RoleEntity mapForSaving(RoleRequest roleRequest) {
        return RoleEntity.builder()
                .name(roleRequest.getName())
                .displayName(roleRequest.getDisplayName())
                .description(roleRequest.getDescription())
                .guardName(roleRequest.getGuardName())
                .build();
    }

    /**
     * Initializes and returns an instance of ProductCreateRequestToProductEntityMapper.
     *
     * @return Initialized ProductCreateRequestToProductEntityMapper instance.
     */
    static RoleRequestToRoleEntityMapper initialize() {
        return Mappers.getMapper(RoleRequestToRoleEntityMapper.class);
    }

}