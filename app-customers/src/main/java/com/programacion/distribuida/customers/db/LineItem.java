package com.programacion.distribuida.customers.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "lineitem")
@Getter
@Setter
public class LineItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "purchaseorder_id")
    private Long orderId;

    @Column(name = "book_isbn")
    private String bookIsbn;

    private Integer quantity;
    private BigDecimal price;
}
