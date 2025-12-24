package com.gabryel.livraria.dto.book;

import java.time.LocalDate;

public record BookRequestDto(String name,
                             LocalDate publicationDate) {

}
