package com.gabryel.livraria.dto.author;

import java.util.List;
import java.util.UUID;

public record Author_BooksResponseDto(UUID id_book,
                                      String author_name,
                                      List<String> book_names) {
}
