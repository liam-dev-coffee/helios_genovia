package com.medexpress.genovia.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import com.medexpress.genovia.model.Consultation;
import com.medexpress.genovia.model.Result;

import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class ResultsTest {

    @BeforeEach
    void setup() {
        PanacheMock.mock(Consultation.class);
    }

    @Test
    void testGetResult_whenConsultationExists() {
        // Arrange
        Consultation consultation = new Consultation();
        consultation.id = 1L;
        consultation.resultPros = "All the pros are here.";
        consultation.resultCons = "All the cons are here.";
        consultation.resultRecommended = true;

        Result mockResult = new Result(
            "All the pros are here.", 
            "All the cons are here.", 
            true);

        when(Consultation.findById(1L)).thenReturn(consultation);

        try (MockedStatic<Result> resultMock = mockStatic(Result.class)) {
            resultMock.when(() -> Result.fromConsultation(consultation)).thenReturn(mockResult);

            // Act & Assert
        given().pathParam("consultationId", 1L)
                .when().get("/result/{consultationId}")
                .then().statusCode(200)
                .body("recommended", is(true))
                .body("pros", is("All the pros are here."))
                .body("cons", is("All the cons are here."))
                .body("recommended", is(true));
        }
    }

    @Test
    void testGetResult_whenConsultationDoesNotExist() {
        when(Consultation.findById(1L)).thenReturn(null);
        given().pathParam("consultationId", 1L)
                .when().get("/result/{consultationId}")
                .then().statusCode(404);
    }
}
