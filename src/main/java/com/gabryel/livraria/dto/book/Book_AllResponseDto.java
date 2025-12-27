package com.gabryel.livraria.dto.book;

import com.gabryel.livraria.dto.comment.Comment_BookResponseDto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record Book_AllResponseDto(UUID id_book,
                                  String book_name,
                                  LocalDate publicationDate,
                                  String publisher_name,
                                  List<String> author_names,
                                  List<Comment_BookResponseDto> comments) {
}
