package com.medexpress.genovia.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class ConsultQuestion extends PanacheEntity{
    public Long productId;
    public String question;
    public Integer progression;
    public AnswerType answerType;
}
