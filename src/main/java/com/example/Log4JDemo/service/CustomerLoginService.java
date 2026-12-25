package com.example.Log4JDemo.service;

import com.example.Log4JDemo.dto.CustomerDetailsDTO;

public interface CustomerLoginService {
    public String authenticateCustomer(CustomerDetailsDTO customerDetailsDTO);
}
