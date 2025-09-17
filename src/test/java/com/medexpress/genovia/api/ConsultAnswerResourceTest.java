package com.medexpress.genovia.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import org.hibernate.Session;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.medexpress.genovia.model.ConsultAnswer;
import com.medexpress.genovia.model.ConsultAnswerBoolean;
import com.medexpress.genovia.model.ConsultAnswerDate;
import com.medexpress.genovia.model.ConsultAnswerDouble;
import com.medexpress.genovia.model.ConsultAnswerKey;
import com.medexpress.genovia.model.ConsultAnswerLong;
import com.medexpress.genovia.model.ConsultAnswerText;
import com.medexpress.genovia.services.ResultProcessor;

import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.TestTransaction;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import jakarta.inject.Inject;

@QuarkusTest
public class ConsultAnswerResourceTest {
    @Inject
    ConsultAnswerResource underTest;
    @InjectMock
    ResultProcessor resultProcessor;
    @InjectMock
    Session session;

    @BeforeAll
    public static void setup() {
    }

    @Test
    void testGetAnswer() {
        ConsultAnswerText textAnswer = new ConsultAnswerText();
        textAnswer.consultationId = 1L;
        textAnswer.progression = 1;
        textAnswer.answer = "test";
        PanacheMock.mock(ConsultAnswer.class);
        when(ConsultAnswer.findById(new ConsultAnswerKey(1L, 1))).thenReturn(textAnswer);
        given().pathParams("consultationId", 1L, "progression", 1)
                .when().get("/consult-answer/{consultationId}/{progression}")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is("test"));
    }

    @Test
    void testGetAnswerNotPresent() {
        PanacheMock.mock(ConsultAnswer.class);
        when(ConsultAnswer.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        given().pathParams("consultationId", 1L, "progression", 1)
                .when().get("/consult-answer/{consultationId}/{progression}")
                .then().statusCode(404);
    }

    @Test
    @TestTransaction
    void testPutAnswerBooleanWhenAnswerIsPresent() {
        ConsultAnswerBoolean booleanAnswerPre = new ConsultAnswerBoolean();
        booleanAnswerPre.consultationId = 1L;
        booleanAnswerPre.progression = 1;
        booleanAnswerPre.answer = false;
        ConsultAnswerBoolean booleanAnswerPost = new ConsultAnswerBoolean();
        booleanAnswerPost.consultationId = 1L;
        booleanAnswerPost.progression = 1;
        booleanAnswerPost.answer = true;
        PanacheMock.mock(ConsultAnswerBoolean.class);
        when(ConsultAnswerBoolean.findById(new ConsultAnswerKey(1L, 1))).thenReturn(booleanAnswerPre);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(booleanAnswerPost)
                .when().put("/consult-answer/boolean/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(true));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerBooleanWhenAnswerIsNotPresent() {
        ConsultAnswerBoolean booleanAnswerPost = new ConsultAnswerBoolean();
        booleanAnswerPost.consultationId = 1L;
        booleanAnswerPost.progression = 1;
        booleanAnswerPost.answer = true;
        PanacheMock.mock(ConsultAnswerBoolean.class);
        when(ConsultAnswerBoolean.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(booleanAnswerPost)
                .when().put("/consult-answer/boolean/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(true));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerDateWhenAnswerIsPresent() {
        Instant now = Instant.now();
        ConsultAnswerDate dateAnswerPre = new ConsultAnswerDate();
        dateAnswerPre.consultationId = 1L;
        dateAnswerPre.progression = 1;
        dateAnswerPre.answer = now.minus(10, ChronoUnit.DAYS);
        ConsultAnswerDate dateAnswerPost = new ConsultAnswerDate();
        dateAnswerPost.consultationId = 1L;
        dateAnswerPost.progression = 1;
        dateAnswerPost.answer = now;
        PanacheMock.mock(ConsultAnswerDate.class);
        when(ConsultAnswerDate.findById(new ConsultAnswerKey(1L, 1))).thenReturn(dateAnswerPre);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(dateAnswerPost)
                .when().put("/consult-answer/date/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(now.toString()));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerDateWhenAnswerIsNotPresent() {
        Instant now = Instant.now();
        ConsultAnswerDate dateAnswerPost = new ConsultAnswerDate();
        dateAnswerPost.consultationId = 1L;
        dateAnswerPost.progression = 1;
        dateAnswerPost.answer = now;
        PanacheMock.mock(ConsultAnswerDate.class);
        when(ConsultAnswerDate.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(dateAnswerPost)
                .when().put("/consult-answer/date/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(now.toString()));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerDoubleWhenAnswerIsPresent() {
        ConsultAnswerDouble doubleAnswerPre = new ConsultAnswerDouble();
        doubleAnswerPre.consultationId = 1L;
        doubleAnswerPre.progression = 1;
        doubleAnswerPre.answer = 1.5;
        ConsultAnswerDouble doubleAnswerPost = new ConsultAnswerDouble();
        doubleAnswerPost.consultationId = 1L;
        doubleAnswerPost.progression = 1;
        doubleAnswerPost.answer = 2.5;
        PanacheMock.mock(ConsultAnswerDouble.class);
        when(ConsultAnswerDouble.findById(new ConsultAnswerKey(1L, 1))).thenReturn(doubleAnswerPre);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(doubleAnswerPost)
                .when().put("/consult-answer/double/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(2.5f));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerDoubleWhenAnswerIsNotPresent() {
        ConsultAnswerDouble doubleAnswerPost = new ConsultAnswerDouble();
        doubleAnswerPost.consultationId = 1L;
        doubleAnswerPost.progression = 1;
        doubleAnswerPost.answer = 2.5;
        PanacheMock.mock(ConsultAnswerDouble.class);
        when(ConsultAnswerDouble.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(doubleAnswerPost)
                .when().put("/consult-answer/double/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(2.5f));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerLongWhenAnswerIsPresent() {
        ConsultAnswerLong longAnswerPre = new ConsultAnswerLong();
        longAnswerPre.consultationId = 1L;
        longAnswerPre.progression = 1;
        longAnswerPre.answer = 1L;
        ConsultAnswerLong longAnswerPost = new ConsultAnswerLong();
        longAnswerPost.consultationId = 1L;
        longAnswerPost.progression = 1;
        longAnswerPost.answer = 2L;
        PanacheMock.mock(ConsultAnswerLong.class);
        when(ConsultAnswerLong.findById(new ConsultAnswerKey(1L, 1))).thenReturn(longAnswerPre);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(longAnswerPost)
                .when().put("/consult-answer/long/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(2));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerLongWhenAnswerIsNotPresent() {

        ConsultAnswerLong longAnswerPost = new ConsultAnswerLong();
        longAnswerPost.consultationId = 1L;
        longAnswerPost.progression = 1;
        longAnswerPost.answer = 2L;
        PanacheMock.mock(ConsultAnswerLong.class);
        when(ConsultAnswerLong.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(longAnswerPost)
                .when().put("/consult-answer/long/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is(2));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerTextWhenAnswerIsPresent() {

        ConsultAnswerText textAnswerPre = new ConsultAnswerText();
        textAnswerPre.consultationId = 1L;
        textAnswerPre.progression = 1;
        textAnswerPre.answer = "testPre";
        ConsultAnswerText textAnswerPost = new ConsultAnswerText();
        textAnswerPost.consultationId = 1L;
        textAnswerPost.progression = 1;
        textAnswerPost.answer = "testPost";
        PanacheMock.mock(ConsultAnswerText.class);
        when(ConsultAnswerText.findById(new ConsultAnswerKey(1L, 1))).thenReturn(textAnswerPre);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(textAnswerPost)
                .when().put("/consult-answer/text/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is("testPost"));
        verify(resultProcessor).processResult(1L);
    }

    @Test
    @TestTransaction
    void testPutAnswerTextWhenAnswerIsNotPresent() {

        ConsultAnswerText textAnswerPost = new ConsultAnswerText();
        textAnswerPost.consultationId = 1L;
        textAnswerPost.progression = 1;
        textAnswerPost.answer = "testPost";
        PanacheMock.mock(ConsultAnswerText.class);
        when(ConsultAnswerText.findById(new ConsultAnswerKey(1L, 1))).thenReturn(null);
        doNothing().when(session).persist(any());
        given().contentType(ContentType.JSON).body(textAnswerPost)
                .when().put("/consult-answer/text/")
                .then().statusCode(200)
                .body("size()", is(3))
                .body("answer", is("testPost"));
        verify(resultProcessor).processResult(1L);
    }
}
