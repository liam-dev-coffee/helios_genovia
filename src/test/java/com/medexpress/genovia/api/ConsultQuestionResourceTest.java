package com.medexpress.genovia.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.medexpress.genovia.model.AnswerType;
import com.medexpress.genovia.model.ConsultQuestion;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class ConsultQuestionResourceTest {

    @BeforeEach
    void setup() {
        PanacheMock.mock(ConsultQuestion.class);
    }

    @Test
    void testFindByProductId() {
        ConsultQuestion consultQ1 = new ConsultQuestion();
        consultQ1.productId = 1L;
        consultQ1.question = "Question 1";
        consultQ1.progression = 1;
        consultQ1.answerType = AnswerType.TEXT;
        
        ConsultQuestion consultQ2 = new ConsultQuestion();
        consultQ2.productId = 1L;
        consultQ2.question = "Question 2";
        consultQ2.progression = 2;
        consultQ2.answerType = AnswerType.LONG;

        @SuppressWarnings("unchecked")
        PanacheQuery<ConsultQuestion> query = Mockito.mock(PanacheQuery.class);
        when(query.list()).thenReturn(List.of(consultQ1, consultQ2));
        when(ConsultQuestion.find("productId", 1L)).thenAnswer(i -> query);

        given().pathParam("id", 1L)
                .when().get("/consult-question/productId/{id}")
                .then().statusCode(200)
                .body("size()", is(2))
                .body("question", hasItems("Question 1", "Question 2"));
    }
}