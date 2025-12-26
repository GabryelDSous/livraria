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
import java.util.UUID;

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

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> toFindById(@PathVariable(name = "id") UUID id){
        PublisherResponseDto responseDto = publisherService.toFindById(id);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> toUpdatePublisher(@PathVariable(name = "id") UUID id, @RequestBody @Valid PublisherRequestDto requestDto){
        PublisherResponseDto responseDto = publisherService.toUpdatePublisher(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeletePublisher(@PathVariable(name = "id") UUID id){
        publisherService.toDeletePublisher(id);
        return ResponseEntity.ok("Publisher was deleted");
    }
}
