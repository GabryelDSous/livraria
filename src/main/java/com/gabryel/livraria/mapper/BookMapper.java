package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.book.BookRequestDto;
import com.gabryel.livraria.dto.book.BookResponseDto;
import com.gabryel.livraria.model.BookModel;

public class BookMapper {

    public static BookModel toModel(BookRequestDto dto){
        BookModel model = new BookModel();
        model.setName(dto.getName());
        model.setPublicationDate(dto.getPublicationDate());
        return model;
    }

    public static BookResponseDto toDto(BookModel model){
        BookResponseDto dto = new BookResponseDto();
        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setPublicationData(model.getPublicationDate());
        return dto;
    }
}
