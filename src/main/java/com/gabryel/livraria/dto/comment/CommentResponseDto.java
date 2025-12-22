package com.gabryel.livraria.dto.comment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponseDto {

    private UUID id;

    private String name;

    private String comment;

    private LocalDateTime postingDate;

    private String book_name;
}
