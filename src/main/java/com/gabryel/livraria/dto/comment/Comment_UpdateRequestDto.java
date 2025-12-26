package com.gabryel.livraria.dto.comment;

import jakarta.validation.constraints.NotBlank;

public record Comment_UpdateRequestDto(@NotBlank String comment) {
}
