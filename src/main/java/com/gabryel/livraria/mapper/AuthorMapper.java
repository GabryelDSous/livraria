package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;

import java.util.ArrayList;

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
        ArrayList<String> books = new ArrayList<>();
        if(model.getBookModels().isEmpty())
            books.add("Author do not have book yet.");
        else{
            books.remove(0);
            for(BookModel bookModel : model.getBookModels())
                books.add(bookModel.getName());
        }
        dto.setBooks(books);
        return dto;
    }
}
