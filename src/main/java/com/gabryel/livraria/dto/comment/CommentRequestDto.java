package com.gabryel.livraria.dto.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CommentRequestDto(@NotBlank String comment_name,
                                @NotBlank String comment,
                                @NotNull UUID id_book) {

}
