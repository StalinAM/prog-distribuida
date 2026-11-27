package com.programacion.distribuida.books.service.interfaces;

import com.programacion.distribuida.books.dtos.BookDto;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<BookDto> findAll();
    Optional<BookDto> findByIdOptional(String isbn);
}