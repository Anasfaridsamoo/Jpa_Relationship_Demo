package com.demo.jpa_relationship_demo.Service;

import com.demo.jpa_relationship_demo.Dto.BookDto;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.List;

public interface BookService {
    BookDto createBook(BookDto bookDto, Integer authorId);
    BookDto updateBook(BookDto bookDto, Integer bookId);
    BookDto getBookById(Integer bookId);
    void deleteBook(Integer bookId);
    List<BookDto> getAllBooks();
}
