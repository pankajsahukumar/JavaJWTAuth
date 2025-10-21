package com.echoconnect.echoconnect.repository;

import com.echoconnect.echoconnect.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
