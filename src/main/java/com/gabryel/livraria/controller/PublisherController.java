package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.dto.publisher.Publisher_BookResponseDto;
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
    public ResponseEntity<PublisherResponseDto> toCreate(@RequestBody @Valid PublisherRequestDto publisherRequestDto){
        PublisherResponseDto publisherResponseDto = publisherService.toCreate(publisherRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(publisherResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDto>> toListAll(){
        List<PublisherResponseDto> publisherResponseDtos = publisherService.toListAll();
        return ResponseEntity.ok(publisherResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publisher_BookResponseDto> toFindById(@PathVariable(name = "id") UUID id_publisher){
        Publisher_BookResponseDto publisher_bookResponseDto = publisherService.toFindById(id_publisher);
        return ResponseEntity.ok(publisher_bookResponseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDto> toUpdatePublisher(@PathVariable(name = "id") UUID id_publisher,
                                                                  @RequestBody @Valid PublisherRequestDto publisherRequestDto){
        PublisherResponseDto publisherResponseDto = publisherService.toUpdatePublisher(id_publisher, publisherRequestDto);
        return ResponseEntity.ok(publisherResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeletePublisher(@PathVariable(name = "id") UUID id_publisher){
        publisherService.toDeletePublisher(id_publisher);
        return ResponseEntity.ok("Publisher was deleted");
    }
}
