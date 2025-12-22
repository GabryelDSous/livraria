package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.PublisherModel;

import java.util.List;

public class PublisherMapper {

    public static PublisherModel toModel(PublisherRequestDto dto){
        PublisherModel model = new PublisherModel();
        model.setName(dto.getName());
        return model;
    }

    public static PublisherResponseDto toDto(PublisherModel model){
        PublisherResponseDto dto = new PublisherResponseDto();
        dto.setId(model.getId());
        dto.setName(model.getName());
        return dto;
    }
}
