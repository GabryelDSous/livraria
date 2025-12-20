package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentResponseDto> toCreate(@RequestBody @Valid CommentRequestDto requestDto){
        CommentResponseDto responseDto = commentService.toCreate(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> toListAll(){
        List<CommentResponseDto> responseDtos = commentService.toListAll();
        return ResponseEntity.ok(responseDtos);
    }
}
