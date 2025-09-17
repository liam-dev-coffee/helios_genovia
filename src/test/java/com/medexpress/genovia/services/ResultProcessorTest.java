package com.medexpress.genovia.services;

import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import com.medexpress.genovia.model.Consultation;
import com.medexpress.genovia.model.Product;

import io.quarkus.panache.mock.PanacheMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;

@QuarkusTest
public class ResultProcessorTest {
    @Inject
    ResultProcessor underTest;

    @BeforeEach
    void setup() {
        PanacheMock.mock(Consultation.class);
        PanacheMock.mock(Product.class);
    }

    @Test
    void testProcessResult() {
        Product product = new Product();
        product.name = "GENOVIAN PEAR AWAY";
        Consultation consultation = new Consultation();
        consultation.productId = 1L;

        when(Consultation.findById(1L)).thenReturn(consultation);
        when(Product.findById(1L)).thenReturn(product);
    
        try (MockedStatic<GenovianPearAwayResultProcessor> mockGparp = mockStatic(GenovianPearAwayResultProcessor.class)) {
            underTest.processResult(1L);
            mockGparp.verify(() -> GenovianPearAwayResultProcessor.processResult(consultation));
        }
    }
    @Test
    void testProcessResultProductNotFound() {
        Product product = null;
        Consultation consultation = new Consultation();
        consultation.productId = 1L;

        when(Consultation.findById(1L)).thenReturn(consultation);
        when(Product.findById(1L)).thenReturn(product);
    
        try (MockedStatic<GenovianPearAwayResultProcessor> mockGparp = mockStatic(GenovianPearAwayResultProcessor.class)) {
            underTest.processResult(1L);
            mockGparp.verifyNoInteractions();
        }
    }

    @Test
    void testProcessResultConsultationNotFound() {
        Product product = new Product();
        product.name = "GENOVIAN PEAR AWAY";
        Consultation consultation = null;

        when(Consultation.findById(1L)).thenReturn(consultation);
        when(Product.findById(1L)).thenReturn(product);
    
        try (MockedStatic<GenovianPearAwayResultProcessor> mockGparp = mockStatic(GenovianPearAwayResultProcessor.class)) {
            underTest.processResult(1L);
            mockGparp.verifyNoInteractions();
        }
    }

}
