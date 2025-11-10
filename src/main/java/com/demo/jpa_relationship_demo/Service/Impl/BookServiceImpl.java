package com.demo.jpa_relationship_demo.Service.Impl;

import com.demo.jpa_relationship_demo.Dto.Request.BookDto;
import com.demo.jpa_relationship_demo.Dto.Response.BookDtoResponse;
import com.demo.jpa_relationship_demo.Entities.Author;
import com.demo.jpa_relationship_demo.Entities.Book;
import com.demo.jpa_relationship_demo.Exception.ResourceNotFoundException;
import com.demo.jpa_relationship_demo.Mapper.BookMapper;
import com.demo.jpa_relationship_demo.Repository.AuthorRepo;
import com.demo.jpa_relationship_demo.Repository.BookRepo;
import com.demo.jpa_relationship_demo.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepo bookRepo;
    private final AuthorRepo authorRepo;
    private final BookMapper bookMapper;
    @Override
    public BookDtoResponse createBook(BookDto bookDto, Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        Book book = this.bookMapper.bookDtoReqToBook(bookDto);
        book.setAuthor(author);
        return this.bookMapper.bookToBookDtoRes(bookRepo.save(book));
    }

    @Override
    public BookDtoResponse updateBook(BookDto bookDto, Integer bookId) {
        Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        book.setTitle(bookDto.getTitle());
        return this.bookMapper.bookToBookDtoRes(bookRepo.save(book));
    }

    @Override
    public BookDtoResponse getBookById(Integer bookId) {
        Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        return this.bookMapper.bookToBookDtoRes(book);
    }

    @Override
    public void deleteBook(Integer bookId) {
Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        this.bookRepo.delete(book);
    }

    @Override
    public List<BookDtoResponse> getAllBooks() {
        List<Book> books = this.bookRepo.findAll();
        return books.stream().map(book -> this.bookMapper.bookToBookDtoRes(book)).toList();
    }
}
