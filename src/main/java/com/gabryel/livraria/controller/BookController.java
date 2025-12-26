package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.book.*;
import com.gabryel.livraria.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponseDto> toCreate(@RequestBody @Valid BookRequestDto requestDto){
        BookResponseDto responseDto = bookService.toCreate(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> toListAll(){
        List<BookResponseDto> models = bookService.toListAll();
        return ResponseEntity.ok(models);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book_AllResponseDto> toFindById(@PathVariable(name = "id") UUID id){
        Book_AllResponseDto responseDto = bookService.toFindById(id);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/save-publisher")
    public ResponseEntity<Book_PublisherResponseDto> toSavePublisher(@RequestBody @Valid Book_PublisherRequestDto requestDto){
        Book_PublisherResponseDto responseDto = bookService.toSavePublisher(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/delete-publisher/{id}")
    public ResponseEntity<String> toDeletePublisher(@PathVariable(name = "id") UUID id){
        bookService.toDeletePublisher(id);
        return ResponseEntity.ok("Publisher was deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> toUpdateBook(@PathVariable(name = "id") UUID id, @RequestBody @Valid BookRequestDto dto){
        BookResponseDto responseDto = bookService.toUpdateBook(id, dto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeleteBook(@PathVariable(name = "id") UUID id){
        bookService.toDeleteBook(id);
        return ResponseEntity.ok("Book was deleted");
    }
}
