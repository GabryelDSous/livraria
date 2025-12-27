package com.gabryel.livraria.dto.author;

import jakarta.validation.constraints.NotBlank;

public record AuthorRequestDto(@NotBlank String author_name) {
}
