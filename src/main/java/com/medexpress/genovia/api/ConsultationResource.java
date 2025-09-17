package com.medexpress.genovia.api;

import java.time.Instant;

import com.medexpress.genovia.model.Consultation;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/consultation")
public class ConsultationResource {
    @Path("{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getConsultation(Long id) {
        Consultation consultation = Consultation.findById(id);
        if (consultation == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(consultation).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response createConsultation(PostConsultation input) {
        if (Consultation.count("customerId", input.username()) > 0) {
            return Response.status(Response.Status.CONFLICT).build();
        }
        Consultation consultation = new Consultation();
        consultation.customerId = input.username();
        consultation.productId = input.productId();
        consultation.createdAt = Instant.now();
        consultation.updatedAt = Instant.now();
        consultation.persist();
        return Response.status(Response.Status.CREATED).entity(consultation).build();
    }
}

record PostConsultation(String username, Long productId) {

}