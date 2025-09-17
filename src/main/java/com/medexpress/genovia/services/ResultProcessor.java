package com.medexpress.genovia.services;

import com.medexpress.genovia.model.Consultation;
import com.medexpress.genovia.model.Product;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ResultProcessor {
    public void processResult(Long consultationId) {
        Consultation consultation = Consultation.findById(consultationId);
        if (consultation == null) {
            return;
        }
        if (consultation.productId != null) {
            Product product = Product.findById(consultation.productId);
            if (product == null) {
                return;
            }
            if (product.name.equals("GENOVIAN PEAR AWAY")) {
                GenovianPearAwayResultProcessor.processResult(consultation);
            }
        }
    }
}