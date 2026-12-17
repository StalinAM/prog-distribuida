package com.programacion.distribuida.customers.repo;

import com.programacion.distribuida.customers.db.LineItem;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class LineItemRepository implements PanacheRepositoryBase<LineItem, Long> {

    public Optional<LineItem> findByOrderIdAndBookIsbn(Long orderId, String bookIsbn) {
        return find("orderId = ?1 and bookIsbn = ?2", orderId, bookIsbn).firstResultOptional();
    }

    public List<LineItem> findByOrderId(Long orderId) {
        return list("orderId", orderId);
    }
}
