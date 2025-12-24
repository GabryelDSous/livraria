package com.gabryel.livraria.dto.book;

import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.dto.comment.Comment_BookResponseDto;
import com.gabryel.livraria.model.CommentModel;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record Book_AllResponseDto(UUID id,
                                  String name,
                                  LocalDate publicationDate,
                                  List<String> authorNames,
                                  List<Comment_BookResponseDto> comments) {
}
