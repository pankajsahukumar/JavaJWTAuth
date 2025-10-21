package com.echoconnect.echoconnect.service.impl;

import com.echoconnect.echoconnect.model.Customer;
import com.echoconnect.echoconnect.repository.CustomerRepository;
import com.echoconnect.echoconnect.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
