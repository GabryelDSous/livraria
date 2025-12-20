package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
