package com.gabryel.livraria.dto.book;

import com.gabryel.livraria.dto.comment.Comment_BookResponseDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record Book_AllResponseDto(UUID id,
                                  String name,
                                  LocalDate publicationDate,
                                  String publisherName,
                                  List<String> authorNames,
                                  List<Comment_BookResponseDto> comments) {
}
