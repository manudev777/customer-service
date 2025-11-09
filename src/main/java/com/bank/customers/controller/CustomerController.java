package com.bank.customers.controller;

import com.bank.customers.dto.CustomerCreateDTO;
import com.bank.customers.exception.NotFoundException;
import com.bank.customers.model.Customer;
import com.bank.customers.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import javax.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Customer> create(@Valid @RequestBody CustomerCreateDTO dto) {
        return service.createCustomer(dto);
    }

    @GetMapping
    public Flux<Customer> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Customer> getById(@PathVariable String id) {
        return service.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Customer not found")));
    }

    @PutMapping("/{id}")
    public Mono<Customer> update(@PathVariable String id, @Valid @RequestBody CustomerCreateDTO dto) {
        return service.updateCustomer(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return service.deleteCustomer(id);
    }

    @GetMapping("/by-document/{documentNumber}")
    public Mono<Customer> byDocument(@PathVariable String documentNumber) {
        return service.findByDocument(documentNumber)
                .switchIfEmpty(Mono.error(new NotFoundException("Customer not found")));
    }
}
