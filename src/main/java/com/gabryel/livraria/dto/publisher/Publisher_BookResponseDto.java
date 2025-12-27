package com.gabryel.livraria.dto.publisher;

import java.util.List;
import java.util.UUID;

public record Publisher_BookResponseDto(UUID id_publisher,
                                        String name_publisher,
                                        List<String> book_names) {
}
