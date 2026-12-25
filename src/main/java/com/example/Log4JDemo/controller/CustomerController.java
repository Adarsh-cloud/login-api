package com.example.Log4JDemo.controller;

import com.example.Log4JDemo.dto.CustomerDetailsDTO;
import com.example.Log4JDemo.service.CustomerLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {
    private CustomerLoginService customerLoginService;


    @Autowired
    public CustomerController(CustomerLoginService customerLoginService) {
        this.customerLoginService = customerLoginService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody CustomerDetailsDTO customerDetailsDTO){
        try {
            return new ResponseEntity<>(customerLoginService.authenticateCustomer(customerDetailsDTO), HttpStatus.OK);
        }
        catch(Exception ex){
            return ResponseEntity.badRequest().build();
        }
    }
}
