package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.dtos.PurchaseOrderDto;
import com.programacion.distribuida.customers.service.interfaces.PurchaseOrderService;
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

@Path("/purchaseorders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PurchaseOrderRest {

    private final PurchaseOrderService purchaseOrderService;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8090")
    Integer httpPort;

    @Inject
    public PurchaseOrderRest(PurchaseOrderService purchaseOrderService) {
        this.purchaseOrderService = purchaseOrderService;
    }

    @GET
    public List<PurchaseOrderDto> findAll() {
        return purchaseOrderService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return purchaseOrderService.findById(id)
                .map(it -> {
                    it.setTotal(it.getTotal() + httpPort);
                    return Response.ok(it).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}
