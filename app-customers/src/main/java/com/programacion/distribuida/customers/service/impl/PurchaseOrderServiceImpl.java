package com.programacion.distribuida.customers.service.impl;

import com.programacion.distribuida.customers.db.Customer;
import com.programacion.distribuida.customers.db.PurchaseOrder;
import com.programacion.distribuida.customers.dtos.PurchaseOrderDto;
import com.programacion.distribuida.customers.repo.CustomerRepository;
import com.programacion.distribuida.customers.repo.PurchaseOrderRepository;
import com.programacion.distribuida.customers.service.interfaces.LineItemService;
import com.programacion.distribuida.customers.service.interfaces.PurchaseOrderService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final CustomerRepository customerRepository;
    private final LineItemService lineItemService;

    @Inject
    public PurchaseOrderServiceImpl(
            PurchaseOrderRepository purchaseOrderRepository,
            CustomerRepository customerRepository,
            LineItemService lineItemService
    ) {
        this.purchaseOrderRepository = purchaseOrderRepository;
        this.customerRepository = customerRepository;
        this.lineItemService = lineItemService;
    }

    @Override
    public List<PurchaseOrderDto> findAll() {
        return purchaseOrderRepository.streamAll()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<PurchaseOrderDto> findById(Long id) {
        return purchaseOrderRepository.findByIdOptional(id)
                .map(this::toDto);
    }

    @Override
    public List<PurchaseOrderDto> findByCustomerId(Long customerId) {
        return purchaseOrderRepository.findByCustomerId(customerId).stream()
                .map(this::toDto)
                .toList();
    }

    private PurchaseOrderDto toDto(PurchaseOrder order) {
        String customerName = order.getCustomerId() != null
                ? customerRepository.findByIdOptional(order.getCustomerId()).map(Customer::getName).orElse(null)
                : null;

        return PurchaseOrderDto.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .customerName(customerName)
                .placedOn(order.getPlacedOn())
                .deliveredOn(order.getDeliveredOn())
                .status(order.getStatus())
                .total(order.getTotal())
                .items(lineItemService.findByOrderId(order.getId()))
                .build();
    }
}
