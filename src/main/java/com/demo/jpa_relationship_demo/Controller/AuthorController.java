package com.demo.jpa_relationship_demo.Controller;

import com.demo.jpa_relationship_demo.Dto.AuthorDto;
import com.demo.jpa_relationship_demo.Entities.Author;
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
    ResponseEntity<AuthorDto> createAuthor(@RequestBody AuthorDto authorDto) {
        AuthorDto author = this.authorService.createAuthor(authorDto);
       return new ResponseEntity<>(author, HttpStatus.CREATED);
    }
    //Update
    @PutMapping("/authors/{id}")
    ResponseEntity<AuthorDto> updateAuthor(@RequestBody AuthorDto authorDto,@PathVariable Integer id) {
        AuthorDto author = this.authorService.updateAuthor(authorDto, id);
        return ResponseEntity.ok(author);
    }
    //Get
    @GetMapping("/authors/{id}")
    ResponseEntity<AuthorDto> getAuthorById(@PathVariable Integer id) {
        AuthorDto author = this.authorService.getAuthorById(id);
        return ResponseEntity.ok(author);
    }
    //GetAll
    @GetMapping("/authors")
    ResponseEntity<List<AuthorDto>> getAllAuthors() {
        List<AuthorDto> authors = this.authorService.getAllAuthors();
        return ResponseEntity.ok(authors);
    }
    //Delete
    @DeleteMapping("/authors/{id}")
    ResponseEntity<ApiResponse> deleteAuthor(@PathVariable Integer id) {
        this.authorService.deleteAuthor(id);
        return new ResponseEntity<>(new ApiResponse("Author Deleted Successfully",true), HttpStatus.OK);
    }
}
