package com.gabryel.livraria.controller;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.dto.comment.Comment_UpdateRequestDto;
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
    public ResponseEntity<CommentResponseDto> toCreate(@RequestBody @Valid CommentRequestDto commentRequestDto){
        CommentResponseDto commentResponseDto = commentService.toCreate(commentRequestDto);
        return ResponseEntity.ok(commentResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> toListAll(){
        List<CommentResponseDto> commentResponseDtos = commentService.toListAll();
        return ResponseEntity.ok(commentResponseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDto> toFindById(@PathVariable(name = "id") UUID id_comment){
        CommentResponseDto commentResponseDto = commentService.toFindById(id_comment);
        return ResponseEntity.ok(commentResponseDto);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<CommentResponseDto>> toFindByName(@PathVariable(name = "name") String name){
        List<CommentResponseDto> commentResponseDtos = commentService.toFindByName(name);
        return ResponseEntity.ok(commentResponseDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentResponseDto> toUpdateComment(@PathVariable(name = "id") UUID id_comment,
                                                              @RequestBody @Valid Comment_UpdateRequestDto comment_updateRequestDto){
        CommentResponseDto commentResponseDto = commentService.toUpdateComment(id_comment, comment_updateRequestDto);
        return ResponseEntity.ok(commentResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> toDeleteComment(@PathVariable(name = "id") UUID id_comment){
        commentService.toDeleteComment(id_comment);
        return ResponseEntity.ok("Comment was deleted");
    }
}
