package com.gabryel.livraria.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record BookRequestDto(@NotBlank String book_name,
                             @NotNull LocalDate publicationDate) {

}
