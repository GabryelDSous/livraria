package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/publishers")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @PostMapping
    public ResponseEntity<PublisherResponseDto> toCreate(@RequestBody @Valid PublisherRequestDto requestDto){
        PublisherResponseDto responseDto = publisherService.toCreate(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDto>> toListAll(){
        List<PublisherResponseDto> responseDtos = publisherService.toListAll();
        return ResponseEntity.ok(responseDtos);
    }
}
