package com.example.Log4JDemo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerDetailsDTO {
    private String userName;
    private String password;
}
