package com.medexpress.genovia.api;

import com.medexpress.genovia.model.Customer;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/customer")
public class CustomerResource {

    @GET
    @Path("{username}")
    @Transactional
    public Response getCustomer(@PathParam("username") String username) {
        Customer customer = Customer.findById(username);
        if (customer == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(customer).build();
    }

    @POST
    @Transactional
    public Response createCustomer(Customer customer) {
        if (Customer.count("username", customer.username) > 0) {
            return Response.status(Response.Status.CONFLICT).build();
        }
        customer.persist();
        return Response.status(Response.Status.CREATED).entity(customer).build();
    }
    
    @PUT
    @Transactional
    public Response updateCustomer(Customer customer) {
        Customer existingCustomer = Customer.findById(customer.username);
        if (existingCustomer == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        existingCustomer.firstName = customer.firstName;
        existingCustomer.lastName = customer.lastName;
        existingCustomer.dateOfBirth = customer.dateOfBirth;
        return Response.ok(existingCustomer).build();
    }
}