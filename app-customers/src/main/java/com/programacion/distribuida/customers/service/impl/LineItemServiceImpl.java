package com.programacion.distribuida.customers.service.impl;

import com.programacion.distribuida.customers.clients.BookRestClient;
import com.programacion.distribuida.customers.db.LineItem;
import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.LineItemDto;
import com.programacion.distribuida.customers.repo.LineItemRepository;
import com.programacion.distribuida.customers.service.interfaces.LineItemService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class LineItemServiceImpl implements LineItemService {

    private static final Logger LOG = Logger.getLogger(LineItemServiceImpl.class);

    private final LineItemRepository lineItemRepository;
    private final BookRestClient bookRestClient;

    @Inject
    public LineItemServiceImpl(LineItemRepository lineItemRepository, @RestClient BookRestClient bookRestClient) {
        this.lineItemRepository = lineItemRepository;
        this.bookRestClient = bookRestClient;
    }

    @Override
    public List<LineItemDto> findAll() {
        return lineItemRepository.streamAll()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<LineItemDto> findByCompositeKey(Long orderId, String bookIsbn) {
        return lineItemRepository.findByOrderIdAndBookIsbn(orderId, bookIsbn)
                .map(this::toDto);
    }

    @Override
    public List<LineItemDto> findByOrderId(Long orderId) {
        return lineItemRepository.findByOrderId(orderId).stream()
                .map(this::toDto)
                .toList();
    }

    private LineItemDto toDto(LineItem item) {
        BookDto book = fetchBook(item.getBookIsbn());
        return LineItemDto.builder()
                .id(item.getId())
                .orderId(item.getOrderId())
                .bookIsbn(item.getBookIsbn())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .book(book)
                .build();
    }

    private BookDto fetchBook(String isbn) {
        try {
            return bookRestClient.findByIsbn(isbn);
        } catch (WebApplicationException | ProcessingException ex) {
            LOG.warnf("No se pudo obtener el libro %s desde app-books: %s", isbn, ex.getMessage());
            return null;
        }
    }
}
