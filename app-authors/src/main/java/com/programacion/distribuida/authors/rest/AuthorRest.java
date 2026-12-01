package com.programacion.distribuida.authors.rest;

import com.programacion.distribuida.authors.db.Author;
import com.programacion.distribuida.authors.repo.AuthorsRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;

@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthorRest {

    final AuthorsRepository authorRepository;

    @Inject
    @ConfigProperty(name = "quarkus.http.port")
    Integer serverPort;

    @Inject
    public AuthorRest(AuthorsRepository authorRepository) {

        this.authorRepository = authorRepository;
    }

    @GET
    public List<Author> getAuthors() {
        return authorRepository.listAll()
                .stream()
                .peek(author -> {
                    var newName = "%s (%d)".formatted(author.getName(), serverPort);
                    author.setName(newName);
                })
                .toList();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        return authorRepository.findByIdOptional(id)
                .map(author -> {
                    var newName = "%s (%d)".formatted(author.getName(), serverPort);
                    author.setName(newName);
                    return Response.ok(author).build();
                })
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    @Path("/find/{isbn}")
    public List<Author> findByBook(@PathParam("isbn") String isbn) {
        return authorRepository.findByBook(isbn)
                .stream()
                .peek(author -> {
                    var newName = "%s (%d)".formatted(author.getName(), serverPort);
                    author.setName(newName);
                })
                .toList();
    }
}
