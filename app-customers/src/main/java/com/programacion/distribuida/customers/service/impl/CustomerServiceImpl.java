package com.programacion.distribuida.customers.service.impl;

import com.programacion.distribuida.customers.db.Customer;
import com.programacion.distribuida.customers.dtos.CustomerDto;
import com.programacion.distribuida.customers.repo.CustomerRepository;
import com.programacion.distribuida.customers.service.interfaces.CustomerService;
import com.programacion.distribuida.customers.service.interfaces.PurchaseOrderService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final PurchaseOrderService purchaseOrderService;

    @Inject
    public CustomerServiceImpl(CustomerRepository customerRepository, PurchaseOrderService purchaseOrderService) {
        this.customerRepository = customerRepository;
        this.purchaseOrderService = purchaseOrderService;
    }

    @Override
    public List<CustomerDto> findAll() {
        return customerRepository.streamAll()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<CustomerDto> findById(Long id) {
        return customerRepository.findByIdOptional(id)
                .map(this::toDto);
    }

    private CustomerDto toDto(Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .version(customer.getVersion())
                .orders(purchaseOrderService.findByCustomerId(customer.getId()))
                .build();
    }
}
