package com.echoconnect.echoconnect.repository;

import com.echoconnect.echoconnect.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, String> {
}
