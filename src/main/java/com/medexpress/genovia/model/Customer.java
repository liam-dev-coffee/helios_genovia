package com.medexpress.genovia.model;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Customer extends PanacheEntityBase {
    @Id
    public String username;
    public String firstName;
    public String lastName;
    public LocalDate dateOfBirth;
}
