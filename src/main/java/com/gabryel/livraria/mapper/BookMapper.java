package com.gabryel.livraria.mapper;

import com.gabryel.livraria.dto.book.*;
import com.gabryel.livraria.dto.comment.Comment_BookResponseDto;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.CommentModel;

import java.util.ArrayList;
import java.util.List;

public class BookMapper {

    public static BookModel toModel(BookRequestDto bookRequestDto){
        BookModel bookModel = new BookModel();
        bookModel.setName(bookRequestDto.book_name());
        bookModel.setPublicationDate(bookRequestDto.publicationDate());
        return bookModel;
    }

    public static BookResponseDto toDto(BookModel bookModel){
        BookResponseDto bookResponseDto = new BookResponseDto(
                bookModel.getId(),
                bookModel.getName(),
                bookModel.getPublicationDate());
        return bookResponseDto;
    }

    public static Book_AllResponseDto toListAllBooksDate(BookModel bookModel){
        List<String> authorNames = new ArrayList<>();
        for(AuthorModel authorName: bookModel.getAuthor())
            authorNames.add(authorName.getName());
        List<Comment_BookResponseDto> commentModels = new ArrayList<>();

        for(CommentModel commentModel: bookModel.getComment()){
            Comment_BookResponseDto commentBookResponseDto = new Comment_BookResponseDto(
                    commentModel.getName(),
                    commentModel.getComment());
            commentModels.add(commentBookResponseDto);
        }

        Book_AllResponseDto book_allResponseDto = new Book_AllResponseDto(
                bookModel.getId(),
                bookModel.getName(),
                bookModel.getPublicationDate(),
                bookModel.getPublisher()==null?"Have no a Publisher": bookModel.getPublisher().getName(),
                authorNames,
                commentModels
        );
        return book_allResponseDto;
    }
    public static Book_PublisherResponseDto toSavePublisherBook(BookModel bookModel){
        Book_PublisherResponseDto book_publisherResponseDto = new Book_PublisherResponseDto(
                bookModel.getName(),
                bookModel.getPublisher().getName()
        );
        return book_publisherResponseDto;
    }
}
