package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.book.BookRequestDto;
import com.gabryel.livraria.dto.book.BookResponseDto;
import com.gabryel.livraria.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<BookResponseDto> toCreate(@RequestBody @Valid BookRequestDto requestDto){
        BookResponseDto responseDto = bookService.toCreate(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> toListAll(){
        List<BookResponseDto> models = bookService.toListAll();
        return ResponseEntity.ok(models);
    }
}
