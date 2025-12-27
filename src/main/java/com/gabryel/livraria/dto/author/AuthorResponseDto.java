package com.gabryel.livraria.dto.author;

import java.util.UUID;

public record AuthorResponseDto(UUID id_author,
                                String author_name) {
}
