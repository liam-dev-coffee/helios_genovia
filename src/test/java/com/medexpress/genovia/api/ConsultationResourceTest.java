package com.medexpress.genovia.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.medexpress.genovia.model.Consultation;

import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.TestTransaction;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.inject.Inject;

@QuarkusTest
public class ConsultationResourceTest {
    @Inject
    ConsultationResource underTest;

    @BeforeEach
    void setup() {
        PanacheMock.mock(Consultation.class);
    }

    @Test
    @TestTransaction
    void testCreateConsultationSuccess() {
        PostConsultation postConsultation = new PostConsultation("testUser", 1L);
        given().contentType(ContentType.JSON).body(postConsultation)
                .when().post("/consultation")
                .then().statusCode(201)
                .body("customerId", is("testUser"))
                .body("productId", is(1));
    }

    @Test
    void testCreateConsultationConflict() {
        PostConsultation postConsultation = new PostConsultation("testUser", 1L);
        when(Consultation.count("customerId", "testUser")).thenReturn(1L);
        given().contentType(ContentType.JSON).body(postConsultation)
                .when().post("/consultation")
                .then().statusCode(409);
    }

    @Test
    void testGetConsultationPresent() {
        Consultation consultation = new Consultation();
        consultation.id = 1L;
        consultation.customerId = "test";
        consultation.productId = 1L;
        consultation.createdAt = Instant.now();
        consultation.updatedAt = Instant.now();
        when(Consultation.findById(1L)).thenReturn(consultation);
        given().pathParams("id", 1L)
                .when().get("/consultation/{id}")
                .then().statusCode(200)
                .body("id", is(1))
                .body("customerId", is("test"))
                .body("productId", is(1))
                .body("createdAt", is(consultation.createdAt.toString()))
                .body("updatedAt", is(consultation.updatedAt.toString()));
    }

    @Test
    void testGetConsultationNotPresent() {
        when(Consultation.findById(1L)).thenReturn(null);
        given().pathParam("id", 1L)
                .when().get("/consultation/{id}")
                .then().statusCode(404);
    }
}
