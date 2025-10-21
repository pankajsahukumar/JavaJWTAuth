package com.echoconnect.echoconnect.auth.model.mapper;
import com.echoconnect.echoconnect.auth.model.Permission;
import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper interface named {@link ListPermissionEntityToListPermissionMapper} for converting {@link List<PermissionEntity>} to {@link List<Permission>}.
 */
@Mapper
public interface ListPermissionEntityToListPermissionMapper {

    PermissionEntityToPermissionMapper permissionEntityToPermissionMapper = Mappers.getMapper(PermissionEntityToPermissionMapper.class);

    default List<Permission> toPermissionList(List<PermissionEntity> productEntities) {

        if (productEntities == null) {
            return null;
        }

        return productEntities.stream()
                .map(permissionEntityToPermissionMapper::map)
                .collect(Collectors.toList());

    }

    /**
     * Initializes and returns an instance of ListProductEntityToListProductMapper.
     *
     * @return Initialized ListProductEntityToListProductMapper instance.
     */
    static ListPermissionEntityToListPermissionMapper initialize() {
        return Mappers.getMapper(ListPermissionEntityToListPermissionMapper.class);
    }

}