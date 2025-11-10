package com.demo.jpa_relationship_demo.Service;

import com.demo.jpa_relationship_demo.Dto.Request.BookDto;
import com.demo.jpa_relationship_demo.Dto.Response.BookDtoResponse;

import java.util.List;

public interface BookService {
    BookDtoResponse createBook(BookDto bookDto, Integer authorId);
    BookDtoResponse updateBook(BookDto bookDto, Integer bookId);
    BookDtoResponse getBookById(Integer bookId);
    void deleteBook(Integer bookId);
    List<BookDtoResponse> getAllBooks();
}
