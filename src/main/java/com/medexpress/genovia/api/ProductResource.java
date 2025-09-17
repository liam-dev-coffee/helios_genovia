package com.medexpress.genovia.api;

import java.util.List;

import com.medexpress.genovia.model.Product;

import io.quarkus.hibernate.orm.rest.data.panache.PanacheEntityResource;
import io.quarkus.rest.data.panache.MethodProperties;
import io.quarkus.rest.data.panache.ResourceProperties;

@ResourceProperties(exposed = false)
public interface ProductResource extends PanacheEntityResource<Product, Long> {
    @MethodProperties(exposed = true)
    List<Product> list();
    @MethodProperties(exposed = true)
    Product get(Long id);
}
