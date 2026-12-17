package com.programacion.distribuida.customers.service.interfaces;

import com.programacion.distribuida.customers.dtos.CustomerDto;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<CustomerDto> findAll();

    Optional<CustomerDto> findById(Long id);
}
