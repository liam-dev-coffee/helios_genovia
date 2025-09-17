package com.medexpress.genovia.api;

import com.medexpress.genovia.model.Consultation;
import com.medexpress.genovia.model.Result;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/result")
public class Results {
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    @Path("{consultationId}")
    public Response getResult(@PathParam("consultationId") Long consultationId) {

        Consultation consultation = Consultation.findById(consultationId);
        if (consultation == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(Result.fromConsultation(consultation)).build();
    }
}
