package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.dtos.LineItemDto;
import com.programacion.distribuida.customers.service.interfaces.LineItemService;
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

@Path("/lineitems")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LineItemRest {

    private final LineItemService lineItemService;

    @Inject
    @ConfigProperty(name = "quarkus.http.port", defaultValue = "8090")
    Integer httpPort;

    @Inject
    public LineItemRest(LineItemService lineItemService) {
        this.lineItemService = lineItemService;
    }

    @GET
    public List<LineItemDto> findAll() {
        return lineItemService.findAll();
    }

    @GET
    @Path("/{orderId}/{bookIsbn}")
    public Response getByCompositeKey(
            @PathParam("orderId") Long orderId,
            @PathParam("bookIsbn") String bookIsbn
    ) {
        return lineItemService.findByCompositeKey(orderId, bookIsbn)
                .map(it -> {
                    it.setBookIsbn(it.getBookIsbn() + " - Puerto: " + httpPort);
                    return Response.ok(it).build();
                })
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}
