package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.dto.publisher.Publisher_BookResponseDto;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.PublisherModel;

import java.util.ArrayList;
import java.util.List;

public class PublisherMapper {

    public static PublisherModel toModel(PublisherRequestDto publisherRequestDto){
        PublisherModel publisherModel = new PublisherModel();
        publisherModel.setName(publisherRequestDto.publisher_name());
        return publisherModel;
    }

    public static PublisherResponseDto toDto(PublisherModel publisherModel){
        PublisherResponseDto publisherResponseDto = new PublisherResponseDto(
                publisherModel.getId(),
                publisherModel.getName()
        );
        return publisherResponseDto;
    }
    
    public static Publisher_BookResponseDto toListPublisherBooks(PublisherModel publisherModel){
        List<String> bookNames = new ArrayList<>();
        for(BookModel bookModel:publisherModel.getBookModels())
            bookNames.add(bookModel.getName());
        Publisher_BookResponseDto publisherBookResponseDto = new Publisher_BookResponseDto(
                publisherModel.getId(),
                publisherModel.getName(),
                bookNames
        );
        return publisherBookResponseDto;
    }
}
