package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.book.BookRequestDto;
import com.gabryel.livraria.dto.book.BookResponseDto;
import com.gabryel.livraria.dto.book.Book_AllResponseDto;
import com.gabryel.livraria.dto.book.Book_AuthorResponseDto;
import com.gabryel.livraria.dto.comment.Comment_BookResponseDto;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.CommentModel;

import java.util.ArrayList;
import java.util.List;

public class BookMapper {

    public static BookModel toModel(BookRequestDto dto){
        BookModel model = new BookModel();
        model.setName(dto.name());
        model.setPublicationDate(dto.publicationDate());
        return model;
    }

    public static BookResponseDto toDto(BookModel model){
        BookResponseDto dto = new BookResponseDto(model.getId(), model.getName(), model.getPublicationDate());
        return dto;
    }

    public static Book_AuthorResponseDto toSaveBookAuthor(BookModel model){
        Book_AuthorResponseDto dto = new Book_AuthorResponseDto(
                model.getId(),
                model.getName(),
                model.getPublicationDate(),
                model.getAuthor().stream().map(AuthorModel::getName).toList());
        return dto;
    }

    public static Book_AllResponseDto toListAllBooksDate(BookModel model){
        List<String> authorNames = new ArrayList<>();
        for(AuthorModel authorName:model.getAuthor())
            authorNames.add(authorName.getName());
        List<Comment_BookResponseDto> commentModels = new ArrayList<>();

        for(CommentModel commentModel:model.getComment()){
            Comment_BookResponseDto commentBookResponseDto = new Comment_BookResponseDto(commentModel.getName(), commentModel.getComment());
            commentModels.add(commentBookResponseDto);
        }

        Book_AllResponseDto dto = new Book_AllResponseDto(
                model.getId(),
                model.getName(),
                model.getPublicationDate(),
                authorNames,
                commentModels
        );
        return dto;
    }
}
