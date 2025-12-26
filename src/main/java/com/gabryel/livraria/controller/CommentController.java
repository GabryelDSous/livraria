package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.dto.comment.Comment_UpdateRequestDto;
import com.gabryel.livraria.model.CommentModel;
import com.gabryel.livraria.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDto> toFindById(@PathVariable(name = "id") UUID id){
        CommentResponseDto responseDto = commentService.toFindById(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<CommentResponseDto>> toFindByName(@PathVariable(name = "name") String name){
        List<CommentResponseDto> responseDtos = commentService.toFindByName(name);
        return ResponseEntity.ok(responseDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentResponseDto> toUpdateComment(@PathVariable(name = "id") UUID id, @RequestBody @Valid Comment_UpdateRequestDto commentUpdateRequestDto){
        CommentResponseDto commentResponseDto = commentService.toUpdateComment(id, commentUpdateRequestDto);
        return ResponseEntity.ok(commentResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeleteComment(@PathVariable(name = "id") UUID id){
        commentService.toDeleteComment(id);
        return ResponseEntity.ok("Comment was deleted");
    }
}
