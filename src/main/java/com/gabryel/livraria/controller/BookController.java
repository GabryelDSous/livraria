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
    public ResponseEntity<BookResponseDto> toCreate(@RequestBody @Valid BookRequestDto bookRequestDto){
        BookResponseDto bookResponseDto = bookService.toCreate(bookRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> toListAll(){
        List<BookResponseDto> bookResponseDtos = bookService.toListAll();
        return ResponseEntity.ok(bookResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book_AllResponseDto> toFindById(@PathVariable(name = "id") UUID id_book){
        Book_AllResponseDto book_allResponseDto = bookService.toFindById(id_book);
        return ResponseEntity.ok(book_allResponseDto);
    }

    @PostMapping("/save-publisher")
    public ResponseEntity<Book_PublisherResponseDto> toSavePublisher(@RequestBody @Valid Book_PublisherRequestDto book_publisherRequestDto){
        Book_PublisherResponseDto responseDto = bookService.toSavePublisher(book_publisherRequestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/delete-publisher/{id}")
    public ResponseEntity<String> toDeletePublisher(@PathVariable(name = "id") UUID id_publisher){
        bookService.toDeletePublisher(id_publisher);
        return ResponseEntity.ok("Publisher was deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> toUpdateBook(@PathVariable(name = "id") UUID id_book,
                                                        @RequestBody @Valid BookRequestDto bookRequestDto){
        BookResponseDto bookResponseDto = bookService.toUpdateBook(id_book, bookRequestDto);
        return ResponseEntity.ok(bookResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeleteBook(@PathVariable(name = "id") UUID id_book){
        bookService.toDeleteBook(id_book);
        return ResponseEntity.ok("Book was deleted");
    }
}
