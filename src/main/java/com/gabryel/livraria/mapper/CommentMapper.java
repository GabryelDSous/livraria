package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.model.CommentModel;

import java.time.LocalDateTime;

public class CommentMapper {

    public static CommentModel toModel(CommentRequestDto dto){
        CommentModel model = new CommentModel();
        model.setName(dto.name());
        model.setComment(dto.comment());
        model.setPostingDate(LocalDateTime.now());
        return model;
    }

    public static CommentResponseDto toDto(CommentModel model){
        CommentResponseDto dto = new CommentResponseDto(
                model.getId(),
                model.getName(),
                model.getComment(),
                model.getPostingDate(),
                model.getBookModel().getName()
        );
        return dto;
    }
}
