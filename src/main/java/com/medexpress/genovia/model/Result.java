package com.medexpress.genovia.model;

public record Result (String pros, String cons, Boolean recommended) {
    public static Result fromConsultation(Consultation consultation) {
        return new Result(consultation.resultPros, consultation.resultCons, consultation.resultRecommended);
    }
}