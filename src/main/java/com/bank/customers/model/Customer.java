package com.bank.customers.model;

import com.bank.customers.dto.CustomerType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "customers")
public class Customer {
    @Id
    private String id;
    private String documentNumber; // DNI, CEX, Passport
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private CustomerType type; // PERSONAL, BUSINESS, VIP, PYME
    // additional fields: address, createdAt, updatedAt, etc.
}
