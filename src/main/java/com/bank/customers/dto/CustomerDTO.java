package com.bank.customers.dto;

import lombok.Data;

@Data
public class CustomerDTO {
    private String id;
    private String documentNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String type;
}
