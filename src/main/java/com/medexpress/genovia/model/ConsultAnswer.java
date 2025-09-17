package com.medexpress.genovia.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "consult_answer")
@IdClass(ConsultAnswerKey.class)
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class ConsultAnswer extends PanacheEntityBase {
    @Id    
    public Long consultationId;
    @Id
    public Integer progression;
}