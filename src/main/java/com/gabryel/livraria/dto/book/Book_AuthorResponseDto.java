package com.gabryel.livraria.dto.book;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record Book_AuthorResponseDto(UUID id_book,
                                     String book_name,
                                     LocalDate publicationDate,
                                     List<String> authorNames) {
}
