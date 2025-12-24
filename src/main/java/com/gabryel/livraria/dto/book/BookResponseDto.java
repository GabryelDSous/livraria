package com.gabryel.livraria.dto.book;

import java.time.LocalDate;
import java.util.UUID;

public record BookResponseDto(UUID id,
                              String name,
                              LocalDate publicationDate) {
}
