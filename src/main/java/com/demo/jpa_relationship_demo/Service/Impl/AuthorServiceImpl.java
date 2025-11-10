package com.demo.jpa_relationship_demo.Service.Impl;

import com.demo.jpa_relationship_demo.Dto.Request.AuthorDto;
import com.demo.jpa_relationship_demo.Dto.Response.AuthorDtoResponse;
import com.demo.jpa_relationship_demo.Entities.Author;
import com.demo.jpa_relationship_demo.Exception.ResourceNotFoundException;
import com.demo.jpa_relationship_demo.Mapper.AuthorMapper;
import com.demo.jpa_relationship_demo.Repository.AuthorRepo;
import com.demo.jpa_relationship_demo.Service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepo authorRepo;
    private final AuthorMapper authorMapper;
    @Override
    public AuthorDtoResponse createAuthor(AuthorDto authorDto) {
        Author author = this.authorMapper.authorDtoReqToAuthor(authorDto);
        return this.authorMapper.authorToAuthorDtoRes((authorRepo.save(author)));
    }

    @Override
    public AuthorDtoResponse updateAuthor(AuthorDto authorDto, Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        author.setName(authorDto.getName());
        return this.authorMapper.authorToAuthorDtoRes(authorRepo.save(author));
    }

    @Override
    public AuthorDtoResponse getAuthorById(Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        return this.authorMapper.authorToAuthorDtoRes(author);
    }

    @Override
    public void deleteAuthor( Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        this.authorRepo.delete(author);
    }

    @Override
    public List<AuthorDtoResponse> getAllAuthors() {
        List<Author> authors = this.authorRepo.findAll();
        return authors.stream().map(author -> this.authorMapper.authorToAuthorDtoRes(author)).toList();
    }
}
