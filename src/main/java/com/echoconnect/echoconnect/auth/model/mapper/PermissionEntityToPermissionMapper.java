package com.echoconnect.echoconnect.auth.model.mapper;

import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import com.echoconnect.echoconnect.common.model.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper interface named {@link PermissionEntityToPermissionMapper} for converting {@link PermissionEntity} to {@link Permission}.
 */
@Mapper
public interface PermissionEntityToPermissionMapper extends BaseMapper<PermissionEntity, Permission> {

    /**
     * Maps ProductEntity to Product.
     *
     * @param source The ProductEntity object to map.
     * @return Product object containing mapped data.
     */
    @Override
    Permission map(PermissionEntity source);

    /**
     * Initializes and returns an instance of ProductEntityToProductMapper.
     *
     * @return Initialized ProductEntityToProductMapper instance.
     */
    static PermissionEntityToPermissionMapper initialize() {
        return Mappers.getMapper(PermissionEntityToPermissionMapper.class);
    }

}
