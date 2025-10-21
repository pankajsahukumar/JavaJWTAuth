package com.echoconnect.echoconnect.controller;

import com.echoconnect.echoconnect.model.Customer;
import com.echoconnect.echoconnect.service.CustomerService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@Validated
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('admin:create')")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
}
