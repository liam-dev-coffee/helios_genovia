package com.medexpress.genovia.model;

import java.time.Instant;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Consultation extends PanacheEntity {
    public String customerId;
    public Long productId;
    public Instant createdAt;
    public Instant updatedAt;
    public String resultPros;
    public String resultCons;
    public Boolean resultRecommended;
}
