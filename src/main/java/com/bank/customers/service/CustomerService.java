package com.bank.customers.service;

import com.bank.customers.dto.CustomerCreateDTO;
import com.bank.customers.dto.CustomerType;
import com.bank.customers.exception.NotFoundException;
import com.bank.customers.model.Customer;
import com.bank.customers.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Mono<Customer> createCustomer(CustomerCreateDTO dto) {
        return repo.findByDocumentNumber(dto.getDocumentNumber())
                .flatMap(existing ->
                        Mono.<Customer>error(new IllegalArgumentException("Customer with document already exists"))
                )
                .switchIfEmpty(Mono.defer(() -> {
                    Customer c = Customer.builder()
                            .documentNumber(dto.getDocumentNumber())
                            .firstName(dto.getFirstName())
                            .lastName(dto.getLastName())
                            .email(dto.getEmail())
                            .phone(dto.getPhone())
                            .type(CustomerType.valueOf(dto.getType()))
                            .build();
                    return repo.save(c);
                }));
    }


    public Flux<Customer> findAll() {
        return repo.findAll();
    }

    public Mono<Customer> findById(String id) {
        return repo.findById(id);
    }

    public Mono<Customer> updateCustomer(String id, CustomerCreateDTO dto) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Customer not found")))
                .flatMap(existing -> {
                    existing.setFirstName(dto.getFirstName());
                    existing.setLastName(dto.getLastName());
                    existing.setEmail(dto.getEmail());
                    existing.setPhone(dto.getPhone());
                    existing.setType(com.bank.customers.dto.CustomerType.valueOf(dto.getType()));
                    return repo.save(existing);
                });
    }

    public Mono<Void> deleteCustomer(String id) {
        return repo.deleteById(id);
    }

    public Mono<Customer> findByDocument(String documentNumber) {
        return repo.findByDocumentNumber(documentNumber);
    }
}
