package com.gabryel.livraria.dto.book;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record Book_AuthorRequestDto(@NotNull UUID id_book,
                                    @NotNull UUID id_author) {
}
