package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.model.AuthorModel;

public class AuthorMapper {

    public static AuthorModel toModel(AuthorRequestDto dto){
        AuthorModel model = new AuthorModel();
        model.setName(dto.getName());
        return model;
    }

    public static AuthorResponseDto toDto(AuthorModel model){
        AuthorResponseDto dto = new AuthorResponseDto();
        dto.setId(model.getId());
        dto.setName(model.getName());
        return dto;
    }
}
