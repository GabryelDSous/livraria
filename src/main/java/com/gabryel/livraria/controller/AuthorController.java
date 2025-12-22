package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.dto.author.Author_Books_RequestDto;
import com.gabryel.livraria.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorResponseDto> toCreate(@RequestBody @Valid AuthorRequestDto requestDto){
        AuthorResponseDto responseDto = authorService.toCreate(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponseDto>> toListAll(){
        List<AuthorResponseDto> models = authorService.toListAll();
        return ResponseEntity.ok(models);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author_BooksResponseDto> toFindById(@PathVariable(name = "id") UUID id){
        Author_BooksResponseDto authorBooksResponseDto = authorService.toFindById(id);
        return ResponseEntity.ok(authorBooksResponseDto);
    }

    @PostMapping("/save-book")
    public ResponseEntity<Author_BooksResponseDto> toSaveBook(@RequestBody @Valid Author_Books_RequestDto requestDto){
        Author_BooksResponseDto responseDto = authorService.toSaveBooks(requestDto);
        return ResponseEntity.ok(responseDto);
    }
}
