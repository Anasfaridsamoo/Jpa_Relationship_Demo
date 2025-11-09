package com.demo.jpa_relationship_demo.Service.Impl;

import com.demo.jpa_relationship_demo.Dto.AuthorDto;
import com.demo.jpa_relationship_demo.Entities.Author;
import com.demo.jpa_relationship_demo.Exception.ResourceNotFoundException;
import com.demo.jpa_relationship_demo.Mapper.AuthorMapper;
import com.demo.jpa_relationship_demo.Repository.AuthorRepo;
import com.demo.jpa_relationship_demo.Service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepo authorRepo;
    private final AuthorMapper authorMapper;
    @Override
    public AuthorDto createAuthor(AuthorDto authorDto) {
        Author author = this.authorMapper.authorDtoToAuthor(authorDto);
        return this.authorMapper.authorToAuthorDto(authorRepo.save(author));
    }

    @Override
    public AuthorDto updateAuthor(AuthorDto authorDto, Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        author.setName(authorDto.getName());
        return this.authorMapper.authorToAuthorDto(authorRepo.save(author));
    }

    @Override
    public AuthorDto getAuthorById(Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        return this.authorMapper.authorToAuthorDto(author);
    }

    @Override
    public void deleteAuthor( Integer authorId) {
        Author author = this.authorRepo.findById(authorId).orElseThrow(()-> new ResourceNotFoundException("Author","Id",authorId));
        this.authorRepo.delete(author);
    }

    @Override
    public List<AuthorDto> getAllAuthors() {
        List<Author> authors = this.authorRepo.findAll();
        return authors.stream().map(author -> this.authorMapper.authorToAuthorDto(author)).toList();
    }
}
