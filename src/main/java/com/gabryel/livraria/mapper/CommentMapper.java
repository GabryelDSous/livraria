package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.model.CommentModel;

import java.time.LocalDateTime;

public class CommentMapper {

    public static CommentModel toModel(CommentRequestDto dto){
        CommentModel model = new CommentModel();
        model.setName(dto.getName());
        model.setComment(dto.getComment());
        model.setPostingDate(LocalDateTime.now());
        model.setId_book(dto.getId_book());
        return model;
    }

    public static CommentResponseDto toDto(CommentModel model){
        CommentResponseDto dto = new CommentResponseDto();
        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setComment(model.getComment());
        dto.setPostingDate(model.getPostingDate());
        dto.setId_book(model.getId_book());
        return dto;
    }
}
