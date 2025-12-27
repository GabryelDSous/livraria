package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;

import java.util.ArrayList;
import java.util.List;

public class AuthorMapper {

    public static AuthorModel toModel(AuthorRequestDto authorRequestDto){
        AuthorModel authorModel = new AuthorModel();
        authorModel.setName(authorRequestDto.author_name());
        return authorModel;
    }

    public static AuthorResponseDto toDto(AuthorModel authorModel){
        AuthorResponseDto authorResponseDto = new AuthorResponseDto(authorModel.getId(), authorModel.getName());
        return authorResponseDto;
    }

    public static Author_BooksResponseDto toSaveAuthorBook(AuthorModel authorModel){
        List<String> booksName = new ArrayList<>();
            for(BookModel bookModel: authorModel.getBookModels()){
                booksName.add(bookModel.getName());
        }
        Author_BooksResponseDto author_booksResponseDto = new Author_BooksResponseDto(
                authorModel.getId(),
                authorModel.getName(),
                booksName
        );
        return author_booksResponseDto;
    }
}
