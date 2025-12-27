package com.gabryel.livraria.dto.comment;

import java.time.LocalDateTime;
import java.util.UUID;


public record CommentResponseDto(UUID id_comment,
                                 String comment_name,
                                 String comment,
                                 LocalDateTime postingDate,
                                 String book_name) {
}
