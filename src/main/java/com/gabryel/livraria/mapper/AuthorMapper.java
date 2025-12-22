package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;

import java.util.ArrayList;
import java.util.List;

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

    public static Author_BooksResponseDto toAuthorBook(AuthorModel model){
        List<String> booksName = new ArrayList<>();
            for(BookModel bookModel:model.getBookModels()){
                booksName.add(bookModel.getName());
        }
        Author_BooksResponseDto authorBooksResponseDto = new Author_BooksResponseDto(
                model.getId(),
                model.getName(),
                booksName
        );
        return authorBooksResponseDto;
    }
}
