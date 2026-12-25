package com.example.Log4JDemo.repository;

import com.example.Log4JDemo.dto.CustomerDetailsDTO;

public interface CustomerLoginRepository {
    public CustomerDetailsDTO findByUserName(String userName);
}
