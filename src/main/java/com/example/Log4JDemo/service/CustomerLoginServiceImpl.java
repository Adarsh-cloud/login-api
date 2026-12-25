package com.example.Log4JDemo.service;

import com.example.Log4JDemo.dto.CustomerDetailsDTO;
import com.example.Log4JDemo.exception.CustomerNotFoundException;
import com.example.Log4JDemo.exception.LoginCredentialsException;
import com.example.Log4JDemo.repository.CustomerLoginRepository;
import com.sun.net.httpserver.Authenticator;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.security.auth.login.LoginException;

@Service
@Slf4j
public class CustomerLoginServiceImpl implements CustomerLoginService{

    private CustomerLoginRepository customerLoginRepository;

    @Autowired
    public CustomerLoginServiceImpl(CustomerLoginRepository customerLoginRepository) {
        this.customerLoginRepository = customerLoginRepository;
    }


    @Override
    public String authenticateCustomer(CustomerDetailsDTO customerDetailsDTO) {
        log.info("Inside authenticate Customer method of service class");
        try {

            CustomerDetailsDTO dbCustomer = customerLoginRepository.findByUserName(customerDetailsDTO.getUserName());
            if ((customerDetailsDTO.getUserName().equals(dbCustomer.getUserName())) &&
                    (customerDetailsDTO.getPassword().equals(dbCustomer.getPassword())
                    )){

                return "SUCCESS";
            }
            else{
                throw new LoginCredentialsException("Invalid Credentials");
            }
        }
        catch(LoginCredentialsException ex1){
            log.error(ex1.getMessage());
            return "FAILURE";
        }
        catch (CustomerNotFoundException ex) {
            log.error("Customer is not Available in the list");
            return "FAILURE";

        }
        catch(Exception e){
            log.error("Ambiguous error");
            throw e;
        }

    }
}
