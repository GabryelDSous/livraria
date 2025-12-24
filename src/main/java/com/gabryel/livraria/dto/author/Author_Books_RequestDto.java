package com.gabryel.livraria.dto.author;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record Author_Books_RequestDto(@NotNull UUID id_author,
                                      @NotNull UUID id_book) {
}
