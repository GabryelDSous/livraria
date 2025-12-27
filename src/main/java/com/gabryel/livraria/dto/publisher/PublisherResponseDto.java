package com.gabryel.livraria.dto.publisher;

import java.util.UUID;
public record PublisherResponseDto(UUID id_publisher,
                                   String publisher_name) {
}
