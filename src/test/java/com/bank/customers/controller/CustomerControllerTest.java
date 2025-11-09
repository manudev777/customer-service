package com.bank.customers.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.Map;

//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CustomerControllerTest {
/*
    @Autowired
    private WebTestClient webTestClient;

    @Test
    void createAndGetCustomer() {
        Map<String, Object> body = Map.of(
                "documentNumber", "12345678",
                "firstName", "Emanuel",
                "lastName", "Pinaud",
                "type", "PERSONAL"
        );

        // create
        webTestClient.post().uri("/customers")
                .bodyValue(body)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isNotEmpty();

        // get all
        webTestClient.get().uri("/customers")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Object.class).hasSize(1);
    }*/
}
