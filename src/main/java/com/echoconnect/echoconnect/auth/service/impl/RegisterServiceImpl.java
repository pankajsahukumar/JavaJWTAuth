package com.echoconnect.echoconnect.auth.service.impl;


import com.echoconnect.echoconnect.auth.model.User;
import com.echoconnect.echoconnect.auth.model.dto.request.RegisterRequest;
import com.echoconnect.echoconnect.auth.model.entity.UserEntity;
import com.echoconnect.echoconnect.auth.model.mapper.RegisterRequestToUserEntityMapper;
import com.echoconnect.echoconnect.auth.model.mapper.UserEntityToUserMapper;
import com.echoconnect.echoconnect.auth.repository.UserRepository;
import com.echoconnect.echoconnect.auth.service.RegisterService;
import com.echoconnect.echoconnect.common.exception.AlreadyExistException;
import com.echoconnect.echoconnect.common.exception.NotFoundException;
import com.echoconnect.echoconnect.model.Organization;
import com.echoconnect.echoconnect.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation named {@link RegisterServiceImpl} for user registration operations.
 */
@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

    private final UserRepository userRepository;

//    private final RoleRepository roleRepository;
//
//    private final PermissionRepository permissionRepository;
    private final OrganizationRepository organizationRepository;
    private final RegisterRequestToUserEntityMapper registerRequestToUserEntityMapper =
            RegisterRequestToUserEntityMapper.initialize();
//
    private final UserEntityToUserMapper userEntityToUserMapper = UserEntityToUserMapper.initialize();

    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new user based on the provided registration request.
     *
     * @param registerRequest The registration request containing user details.
     * @return The registered user entity.
     */
    @Override
    public User registerUser(RegisterRequest registerRequest) {

        if (userRepository.existsUserEntityByEmail(registerRequest.getEmail())) {
            throw new AlreadyExistException("The email is already used for another user : " + registerRequest.getEmail());
        }

        final UserEntity userEntityToBeSaved = registerRequestToUserEntityMapper.mapForSaving(registerRequest);

        userEntityToBeSaved.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

        Organization organization = organizationRepository.findById(registerRequest.getOrganizationId())
                .orElseThrow(() -> new NotFoundException("Organization not found with id: " + registerRequest.getOrganizationId()));

        userEntityToBeSaved.setOrganization(organization);

//        List<RoleEntity> roles = registerRequest.getRole().stream()
//                .map(roleName -> roleRepository.findByName(roleName)
//                        .orElseThrow(() -> new NotFoundException(roleName)))
//                .collect(Collectors.toList());

//        roles.forEach(role -> role.setPermissions(
//                registerRequest.getPermissions().stream()
//                        .map(permissionName -> permissionRepository.findByName(permissionName)
//                                .orElseThrow(() -> new PermissionNotFoundException(permissionName)))
//                        .collect(Collectors.toList())
//        ));

//        userEntityToBeSaved.setRoles(roles);

        final UserEntity savedUserEntity = userRepository.save(userEntityToBeSaved);

        return userEntityToUserMapper.map(savedUserEntity);

    }

}