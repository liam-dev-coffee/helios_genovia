package com.medexpress.genovia.api;

import java.util.List;

import com.medexpress.genovia.model.ConsultQuestion;

import io.quarkus.hibernate.orm.rest.data.panache.PanacheEntityResource;
import io.quarkus.rest.data.panache.MethodProperties;
import io.quarkus.rest.data.panache.ResourceProperties;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

@ResourceProperties(exposed = false)
public interface ConsultQuestionResource extends PanacheEntityResource<ConsultQuestion, Long> {
    @GET
    @Path("/productId/{id}")
    @Produces("application/json")
    @MethodProperties(exposed = true)
    default List<ConsultQuestion> findByProductId(@PathParam("id") Long id) {
        return ConsultQuestion.find("productId", id).list();
    }
}
