package com.demo.jpa_relationship_demo.Controller;

import com.demo.jpa_relationship_demo.Dto.Request.AuthorDto;
import com.demo.jpa_relationship_demo.Dto.Response.AuthorDtoResponse;
import com.demo.jpa_relationship_demo.PayLoad.ApiResponse;
import com.demo.jpa_relationship_demo.Service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    //Create
    @PostMapping("/authors")
    ResponseEntity<AuthorDtoResponse> createAuthor(@RequestBody AuthorDto authorDto) {
        AuthorDtoResponse author = this.authorService.createAuthor(authorDto);
       return new ResponseEntity<>(author, HttpStatus.CREATED);
    }
    //Update
    @PutMapping("/authors/{id}")
    ResponseEntity<AuthorDtoResponse> updateAuthor(@RequestBody AuthorDto authorDto,@PathVariable Integer id) {
        AuthorDtoResponse author = this.authorService.updateAuthor(authorDto, id);
        return ResponseEntity.ok(author);
    }
    //Get
    @GetMapping("/authors/{id}")
    ResponseEntity<AuthorDtoResponse> getAuthorById(@PathVariable Integer id) {
        AuthorDtoResponse author = this.authorService.getAuthorById(id);
        return ResponseEntity.ok(author);
    }
    //GetAll
    @GetMapping("/authors")
    ResponseEntity<List<AuthorDtoResponse>> getAllAuthors() {
        List<AuthorDtoResponse> authors = this.authorService.getAllAuthors();
        return ResponseEntity.ok(authors);
    }
    //Delete
    @DeleteMapping("/authors/{id}")
    ResponseEntity<ApiResponse> deleteAuthor(@PathVariable Integer id) {
        this.authorService.deleteAuthor(id);
        return new ResponseEntity<>(new ApiResponse("Author Deleted Successfully",true), HttpStatus.OK);
    }
}
