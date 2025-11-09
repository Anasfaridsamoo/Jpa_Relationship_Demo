package com.demo.jpa_relationship_demo.Service.Impl;

import com.demo.jpa_relationship_demo.Dto.BookDto;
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
    public BookDto createBook(BookDto bookDto, Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        Book book = this.bookMapper.bookDtoToBook(bookDto);
        book.setAuthor(author);
        return this.bookMapper.bookToBookDto(bookRepo.save(book));
    }

    @Override
    public BookDto updateBook(BookDto bookDto, Integer bookId) {
        Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        book.setTitle(bookDto.getTitle());
        return this.bookMapper.bookToBookDto(bookRepo.save(book));
    }

    @Override
    public BookDto getBookById(Integer bookId) {
        Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        return this.bookMapper.bookToBookDto(book);
    }

    @Override
    public void deleteBook(Integer bookId) {
Book book = this.bookRepo.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("Book","Id",bookId));
        this.bookRepo.delete(book);
    }

    @Override
    public List<BookDto> getAllBooks() {
        List<Book> books = this.bookRepo.findAll();
        return books.stream().map(book -> this.bookMapper.bookToBookDto(book)).toList();
    }
}
