package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksRequestDto;
import com.gabryel.livraria.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
    public ResponseEntity<AuthorResponseDto> toCreate(@RequestBody @Valid AuthorRequestDto authorRequestDto){
        AuthorResponseDto authorResponseDto = authorService.toCreate(authorRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(authorResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponseDto>> toListAll(){
        List<AuthorResponseDto> authorResponseDtos = authorService.toListAll();
        return ResponseEntity.ok(authorResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author_BooksResponseDto> toFindById(@PathVariable(name = "id") UUID id_author){
        Author_BooksResponseDto author_booksResponseDto = authorService.toFindById(id_author);
        return ResponseEntity.ok(author_booksResponseDto);
    }

    @PostMapping("/save-book")
    public ResponseEntity<Author_BooksResponseDto> toSaveBook(@RequestBody @Valid Author_BooksRequestDto author_booksRequestDto){
        Author_BooksResponseDto author_booksResponseDto = authorService.toSaveBooks(author_booksRequestDto);
        return ResponseEntity.ok(author_booksResponseDto);
    }

    @DeleteMapping
    public ResponseEntity<String> toDeleteBook(@RequestBody @Valid Author_BooksRequestDto author_booksRequestDto){
        authorService.toDeleteBook(author_booksRequestDto);
        return ResponseEntity.ok("Book was deleted!");
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponseDto> toUpdate(@PathVariable(name = "id") UUID id_author,
                                                      @RequestBody @Valid AuthorRequestDto authorRequestDto){
        AuthorResponseDto authorResponseDto = authorService.toUpdate(id_author, authorRequestDto);
        return ResponseEntity.ok(authorResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDelete(@PathVariable(name = "id") UUID id_author){
        authorService.toDelete(id_author);
        return ResponseEntity.ok("Author was deleted");
    }
}
