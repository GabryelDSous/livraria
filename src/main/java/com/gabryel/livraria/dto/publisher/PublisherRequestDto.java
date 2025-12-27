package com.gabryel.livraria.dto.publisher;

import jakarta.validation.constraints.NotBlank;

public record PublisherRequestDto(@NotBlank String publisher_name) {
}
