package com.echoconnect.echoconnect.auth.repository;

import com.echoconnect.echoconnect.auth.model.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<PermissionEntity, String> {
    Optional<PermissionEntity> findByName(String name);
    boolean existsPermissionByName(final String name);
}
