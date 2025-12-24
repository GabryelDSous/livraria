package com.gabryel.livraria.dto.comment;

import java.time.LocalDateTime;
import java.util.UUID;


public record CommentResponseDto(UUID id,
                                 String name,
                                 String comment,
                                 LocalDateTime postingDate,
                                 String bookName) {
}
