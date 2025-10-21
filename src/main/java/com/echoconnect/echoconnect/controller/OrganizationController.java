package com.echoconnect.echoconnect.controller;

import com.echoconnect.echoconnect.auth.model.Token;
import com.echoconnect.echoconnect.auth.model.dto.request.LoginRequest;
import com.echoconnect.echoconnect.auth.service.LoginService;
import com.echoconnect.echoconnect.common.model.dto.response.CustomResponse;
import com.echoconnect.echoconnect.model.Organization;
import com.echoconnect.echoconnect.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")

public class OrganizationController {
    private final OrganizationService organizationService;
    private final LoginService loginService;

    public OrganizationController(OrganizationService organizationService,LoginService loginService) {
        this.loginService=loginService;
        this.organizationService = organizationService;
    }

    @GetMapping
    public List<Organization> getAllOrganizations() {
        return organizationService.getAllOrganizations();
    }

}
