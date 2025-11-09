package com.bank.customers.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class CustomerCreateDTO {
    @NotBlank
    private String documentNumber;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String email;
    private String phone;

    @NotBlank
    private String type; // PERSONAL, BUSINESS, VIP, PYME
}
