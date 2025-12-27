package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.model.CommentModel;

import java.time.LocalDateTime;

public class CommentMapper {

    public static CommentModel toModel(CommentRequestDto commentRequestDto){
        CommentModel commentModel = new CommentModel();
        commentModel.setName(commentRequestDto.comment_name());
        commentModel.setComment(commentRequestDto.comment());
        commentModel.setPostingDate(LocalDateTime.now());
        return commentModel;
    }

    public static CommentResponseDto toDto(CommentModel commentModel){
        CommentResponseDto commentResponseDto = new CommentResponseDto(
                commentModel.getId(),
                commentModel.getName(),
                commentModel.getComment(),
                commentModel.getPostingDate(),
                commentModel.getBookModel().getName()
        );
        return commentResponseDto;
    }
}
