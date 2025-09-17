package com.medexpress.genovia.model;

import java.time.Instant;

import jakarta.persistence.Entity;

@Entity
public class ConsultAnswerDate extends ConsultAnswer {
    public Instant answer;

}
