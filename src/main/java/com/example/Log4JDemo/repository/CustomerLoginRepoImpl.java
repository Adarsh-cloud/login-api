package com.example.Log4JDemo.repository;

import com.example.Log4JDemo.dto.CustomerDetailsDTO;
import com.example.Log4JDemo.exception.CustomerNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
@Repository
@Slf4j
public class CustomerLoginRepoImpl implements CustomerLoginRepository{

    @Override
    public CustomerDetailsDTO findByUserName(String userName) {
        log.info("Inside the CustomerLoginRepoImpl of repo class");
        Map<String,String> customerDetails= new HashMap<>();
        customerDetails.put("adarsh","adarsh123");
        customerDetails.put("dhruv","dhruv123");
        if(customerDetails.containsKey(userName)){
            log.info("Customer present in the repo of repository");
            return new CustomerDetailsDTO(userName,customerDetails.get(userName));
        }
        else{
            log.warn("Inside the else condition");
            throw new CustomerNotFoundException(userName+" not present in our list");

        }
    }
}
