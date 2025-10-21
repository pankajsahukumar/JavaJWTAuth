package com.echoconnect.echoconnect.service.impl;

import com.echoconnect.echoconnect.model.Organization;
import com.echoconnect.echoconnect.repository.OrganizationRepository;
import com.echoconnect.echoconnect.service.OrganizationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationServiceImpl implements OrganizationService {
    private final OrganizationRepository organizationRepository;
    public OrganizationServiceImpl(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }
}
