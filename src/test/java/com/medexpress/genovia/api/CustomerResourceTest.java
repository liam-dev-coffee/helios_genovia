package com.medexpress.genovia.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.medexpress.genovia.model.Customer;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.transaction.Transactional;

@QuarkusTest
public class CustomerResourceTest {

    @BeforeEach
    @Transactional
    void cleanDatabase() {
        Customer.deleteAll();
    }

    @Test
    @Transactional
    void testCreateCustomerSuccess() {
        Customer customer = new Customer();
        customer.username = "test";
        customer.firstName = "Test";
        customer.lastName = "User";
        customer.dateOfBirth = LocalDate.of(2000, 1, 1);
        given().contentType(ContentType.JSON).body(customer)
                .when().post("/customer")
                .then().statusCode(201)
                .body("username", is("test"))
                .body("firstName", is("Test"))
                .body("lastName", is("User"))
                .body("dateOfBirth", is("2000-01-01"));
    }

    @Test
    @Transactional
    void testCreateCustomerConflict() {
        Customer existingCustomer = new Customer();
        existingCustomer.username = "test";
        existingCustomer.firstName = "Existing";
        existingCustomer.lastName = "User";
        existingCustomer.dateOfBirth = LocalDate.of(1990, 1, 1);
        given().contentType(ContentType.JSON).body(existingCustomer)
                .when().post("/customer")
                .then().statusCode(201);

        Customer newCustomer = new Customer();
        newCustomer.username = "test";
        newCustomer.firstName = "New";
        newCustomer.lastName = "User";
        newCustomer.dateOfBirth = LocalDate.of(2000, 1, 1);
        given().contentType(ContentType.JSON).body(newCustomer)
                .when().post("/customer")
                .then().statusCode(409);
    }

    @Test
    @Transactional
    void testGetCustomerPresent() {
        Customer customer = new Customer();
        customer.username = "test";
        customer.firstName = "Test";
        customer.lastName = "User";
        customer.dateOfBirth = LocalDate.of(2000, 1, 1);
        given().contentType(ContentType.JSON).body(customer)
                .when().post("/customer")
                .then().statusCode(201);
        given().pathParam("username", "test")
                .when().get("/customer/{username}")
                .then().statusCode(200)
                .body("username", is("test"))
                .body("firstName", is("Test"))
                .body("lastName", is("User"))
                .body("dateOfBirth", is("2000-01-01"));
    }

    @Test
    @Transactional
    void testGetCustomerNotPresent() {
        // No customer 'test' exists in the DB for this transaction
        given().pathParam("username", "test")
                .when().get("/customer/{username}")
                .then().statusCode(404);
    }

    @Test
    @Transactional
    void testUpdateCustomerPresent() {
        // Arrange
        Customer customerOld = new Customer();
        customerOld.username = "test";
        customerOld.firstName = "Test";
        customerOld.lastName = "User";
        customerOld.dateOfBirth = LocalDate.of(2000, 1, 1);
        given().contentType(ContentType.JSON).body(customerOld)
                .when().post("/customer")
                .then().statusCode(201);
        Customer customerNew = new Customer();
        customerNew.username = "test";
        customerNew.firstName = "TestNew";
        customerNew.lastName = "UserNew";
        customerNew.dateOfBirth = LocalDate.of(2005, 1, 1);
        given().contentType(ContentType.JSON).body(customerNew)
                .when().put("/customer")
                .then().statusCode(200)
                .body("username", is("test"))
                .body("firstName", is("TestNew"))
                .body("lastName", is("UserNew"))
                .body("dateOfBirth", is("2005-01-01"));

    }

    @Test
    @Transactional
    void testUpdateCustomerNotPresent() {
        Customer customerNew = new Customer();
        customerNew.username = "test";
        customerNew.firstName = "TestNew";
        customerNew.lastName = "UserNew";
        customerNew.dateOfBirth = LocalDate.of(2005, 1, 1);
        // No customer 'test' exists, so this should fail
        given().contentType(ContentType.JSON).body(customerNew)
                .when().put("/customer")
                .then().statusCode(404);

    }
}