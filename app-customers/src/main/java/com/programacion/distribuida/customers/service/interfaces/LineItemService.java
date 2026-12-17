package com.programacion.distribuida.customers.service.interfaces;

import com.programacion.distribuida.customers.dtos.LineItemDto;

import java.util.List;
import java.util.Optional;

public interface LineItemService {
    List<LineItemDto> findAll();

    Optional<LineItemDto> findByCompositeKey(Long orderId, String bookIsbn);

    List<LineItemDto> findByOrderId(Long orderId);
}
