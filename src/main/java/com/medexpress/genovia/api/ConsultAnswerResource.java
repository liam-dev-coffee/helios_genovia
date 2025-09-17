package com.medexpress.genovia.api;

import com.medexpress.genovia.model.ConsultAnswer;
import com.medexpress.genovia.model.ConsultAnswerBoolean;
import com.medexpress.genovia.model.ConsultAnswerDate;
import com.medexpress.genovia.model.ConsultAnswerDouble;
import com.medexpress.genovia.model.ConsultAnswerKey;
import com.medexpress.genovia.model.ConsultAnswerLong;
import com.medexpress.genovia.model.ConsultAnswerText;
import com.medexpress.genovia.services.ResultProcessor;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/consult-answer")
public class ConsultAnswerResource {
    @Inject
    ResultProcessor resultProcessor;

    @Produces(MediaType.APPLICATION_JSON)
    @GET
    @Path("{consultationId}/{progression}")
    public Response getAnswer(@PathParam("consultationId") Long consultationId,
            @PathParam("progression") Integer progression) {

        ConsultAnswer result = ConsultAnswer.findById(new ConsultAnswerKey(consultationId, progression));
        if (result == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(result).build();

    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("boolean")
    @Transactional
    public Response putAnswerBoolean(ConsultAnswerBoolean input) {
        ConsultAnswerBoolean result = ConsultAnswerBoolean
                .findById(new ConsultAnswerKey(input.consultationId, input.progression));
        if (result == null) {
            result = new ConsultAnswerBoolean();
            result.consultationId = input.consultationId;
            result.progression = input.progression;
        }
        result.answer = input.answer;
        result.persistAndFlush();
        resultProcessor.processResult(result.consultationId);
        return Response.ok(result).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("date")
    @Transactional
    public Response putAnswerDate(ConsultAnswerDate input) {
        ConsultAnswerDate result = ConsultAnswerDate
                .findById(new ConsultAnswerKey(input.consultationId, input.progression));
        if (result == null) {
            result = new ConsultAnswerDate();
            result.consultationId = input.consultationId;
            result.progression = input.progression;
        }
        result.answer = input.answer;
        result.persistAndFlush();
        resultProcessor.processResult(result.consultationId);
        return Response.ok(result).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("double")
    @Transactional
    public Response putAnswerDouble(ConsultAnswerDouble input) {
        ConsultAnswerDouble result = ConsultAnswerDouble
                .findById(new ConsultAnswerKey(input.consultationId, input.progression));
        if (result == null) {
            result = new ConsultAnswerDouble();
            result.consultationId = input.consultationId;
            result.progression = input.progression;
        }
        result.answer = input.answer;
        result.persistAndFlush();
        resultProcessor.processResult(result.consultationId);
        return Response.ok(result).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("long")
    @Transactional
    public Response putAnswerLong(ConsultAnswerLong input) {
        ConsultAnswerLong result = ConsultAnswerLong
                .findById(new ConsultAnswerKey(input.consultationId, input.progression));
        if (result == null) {
            result = new ConsultAnswerLong();
            result.consultationId = input.consultationId;
            result.progression = input.progression;
        }
        result.answer = input.answer;
        result.persistAndFlush();
        resultProcessor.processResult(result.consultationId);
        return Response.ok(result).build();
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("text")
    @Transactional
    public Response putAnswerText(ConsultAnswerText input) {
        ConsultAnswerText result = ConsultAnswerText
                .findById(new ConsultAnswerKey(input.consultationId, input.progression));
        if (result == null) {
            result = new ConsultAnswerText();
            result.consultationId = input.consultationId;
            result.progression = input.progression;
        }
        result.answer = input.answer;
        result.persistAndFlush();
        resultProcessor.processResult(result.consultationId);
        return Response.ok(result).build();
    }
}