package com.medexpress.genovia.api;

import java.util.List;

import com.medexpress.genovia.model.AnswerType;
import com.medexpress.genovia.model.ConsultQuestion;
import com.medexpress.genovia.model.Product;

import io.quarkus.arc.profile.IfBuildProfile;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
// This class is used to initialize the database with some test data.
@Path("/init")
@IfBuildProfile("dev")
public class InitTest {
    @Transactional
    @PUT
    public Response init() {
        // Create a new product
        Product product = new Product();
        product.name = "GENOVIAN PEAR AWAY";
        product.description = "Genovian Pear allergy treatment";
        product.persistAndFlush();

        // Create the corresponding questions
        ConsultQuestion consultQuestion1 = new ConsultQuestion();
        consultQuestion1.productId = product.id;
        consultQuestion1.question = "What are your symptoms?";
        consultQuestion1.progression = 1;
        consultQuestion1.answerType = AnswerType.TEXT;
        consultQuestion1.persistAndFlush();
        ConsultQuestion consultQuestion2 = new ConsultQuestion();
        consultQuestion2.productId = product.id;
        consultQuestion2.question = "How severe are your symptoms? (1-10)";
        consultQuestion2.progression = 2;
        consultQuestion2.answerType = AnswerType.LONG;
        consultQuestion2.persistAndFlush();
        ConsultQuestion consultQuestion3 = new ConsultQuestion();
        consultQuestion3.productId = product.id;
        consultQuestion3.question = "Are you allergic to PearNoPuff?";
        consultQuestion3.progression = 3;
        consultQuestion3.answerType = AnswerType.BOOLEAN;
        consultQuestion3.persistAndFlush();

        return Response.status(Response.Status.CREATED).entity(new InitResponse(List.of(product), List.of(consultQuestion1, consultQuestion2, consultQuestion3))).build();
    }
}

record InitResponse (List<Product> products, List<ConsultQuestion> questions) {

}