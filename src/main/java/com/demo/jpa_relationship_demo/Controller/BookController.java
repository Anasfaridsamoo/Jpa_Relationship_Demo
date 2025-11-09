package com.demo.jpa_relationship_demo.Controller;

import com.demo.jpa_relationship_demo.Dto.BookDto;
import com.demo.jpa_relationship_demo.PayLoad.ApiResponse;
import com.demo.jpa_relationship_demo.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final GenericHttpMessageConverter genericHttpMessageConverter;

    //Create
    @PostMapping("/books/author/{authorId}")
    ResponseEntity<BookDto> CreateBook(@RequestBody BookDto bookDto,@PathVariable Integer authorId) {
        BookDto createdBook = this.bookService.createBook(bookDto,authorId);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }
    //Update
    @PutMapping("/books/{bookId}")
    ResponseEntity<BookDto> UpdateBook(@RequestBody BookDto bookDto, @PathVariable Integer bookId) {
        BookDto updatedBook = this.bookService.updateBook(bookDto, bookId);
        return ResponseEntity.ok(updatedBook);
    }
    //Get
    @GetMapping("/books/{bookId}")
    ResponseEntity<BookDto> GetBookById(@PathVariable Integer bookId) {
        BookDto bookDto = this.bookService.getBookById(bookId);
        return ResponseEntity.ok(bookDto);
    }
    //GetAll
    @GetMapping("/books")
    ResponseEntity<List<BookDto>> GetAllBooks() {
        return ResponseEntity.ok(this.bookService.getAllBooks());
    }
    //Delete
    @DeleteMapping("/books/{bookId}")
    ResponseEntity<ApiResponse> DeleteBook(@PathVariable Integer bookId) {
        this.bookService.deleteBook(bookId);
        return new ResponseEntity<>(new ApiResponse("Book Deleted Successfully", true), HttpStatus.OK);
    }
}
