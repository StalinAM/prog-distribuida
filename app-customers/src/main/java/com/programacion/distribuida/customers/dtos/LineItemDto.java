package com.programacion.distribuida.customers.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LineItemDto {
    private Long id;
    private Long orderId;
    private String bookIsbn;
    private Integer quantity;
    private BigDecimal price;
    private BookDto book;
}
