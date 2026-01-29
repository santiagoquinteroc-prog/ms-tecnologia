package com.reto.ms_tecnologia.adapters_in.web;

import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaCreateRequest;
import com.reto.ms_tecnologia.adapters_in.web.dto.TecnologiaResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class TecnologiaEndpointsIT {

    @Container
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("tecnologia_db")
            .withUsername("app")
            .withPassword("app")
            .withInitScript("init.sql");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.r2dbc.url", () ->
                "r2dbc:mysql://" + mysql.getHost() + ":" + mysql.getMappedPort(3306) + "/tecnologia_db");
        registry.add("spring.r2dbc.username", mysql::getUsername);
        registry.add("spring.r2dbc.password", mysql::getPassword);
    }

    @Autowired
    WebTestClient webTestClient;

    @Test
    void postOk() {
        TecnologiaCreateRequest request = new TecnologiaCreateRequest("Java", "Lenguaje");

        webTestClient.post()
                .uri("/tecnologias")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(TecnologiaResponse.class)
                .value(response -> {
                    assert response.getId() != null;
                    assert "Java".equals(response.getNombre());
                });
    }

    @Test
    void postDuplicadoRetornaConflict() {
        TecnologiaCreateRequest request = new TecnologiaCreateRequest("Spring", "Framework");

        webTestClient.post()
                .uri("/tecnologias")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated();

        webTestClient.post()
                .uri("/tecnologias")
                .bodyValue(request)
                .exchange()
                .expectStatus().isEqualTo(409);
    }

    @Test
    void getByIdOk() {
        TecnologiaCreateRequest request = new TecnologiaCreateRequest("Kotlin", "JVM");

        TecnologiaResponse created = webTestClient.post()
                .uri("/tecnologias")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(TecnologiaResponse.class)
                .returnResult()
                .getResponseBody();

        webTestClient.get()
                .uri("/tecnologias/{id}", created.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody(TecnologiaResponse.class)
                .value(resp -> {
                    assert resp.getId().equals(created.getId());
                    assert "Kotlin".equals(resp.getNombre());
                });
    }

    @Test
    void getByIdNotFoundRetorna404() {
        webTestClient.get()
                .uri("/tecnologias/{id}", 999999L)
                .exchange()
                .expectStatus().isNotFound();
    }
}


