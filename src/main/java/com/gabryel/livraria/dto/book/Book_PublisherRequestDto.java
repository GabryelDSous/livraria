package com.gabryel.livraria.dto.book;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record Book_PublisherRequestDto(@NotNull UUID id_book,
                                       @NotNull UUID id_publisher) {
}
