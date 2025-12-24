package com.gabryel.livraria.dto.author;

import java.util.List;
import java.util.UUID;

public record Author_BooksResponseDto(UUID id,
                                      String name,
                                      List<String> bookNames) {
}
