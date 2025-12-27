package com.gabryel.livraria.dto.book;

import java.time.LocalDate;
import java.util.UUID;

public record BookResponseDto(UUID id_book,
                              String book_name,
                              LocalDate publicationDate) {
}
