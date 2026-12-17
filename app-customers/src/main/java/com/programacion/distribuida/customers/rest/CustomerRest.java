package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.dtos.CustomerDto;
import com.programacion.distribuida.customers.service.interfaces.CustomerService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerRest {

    private final CustomerService customerService;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8090")
    Integer httpPort;

    @Inject
    public CustomerRest(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GET
    public List<CustomerDto> findAll() {
        return customerService.findAll()
                .stream()
                .peek(author -> {
                    var newName = "%s (%d)".formatted(author.getName(), httpPort);
                    author.setName(newName);
                })
                .toList();

    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return customerService.findById(id)
                .map(it -> {
                    var newName = "%s (%d)".formatted(it.getName(), httpPort);
                    it.setName(newName);
                    return Response.ok(it).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}
