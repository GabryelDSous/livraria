package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.book.*;
import com.gabryel.livraria.exception.BookException;
import com.gabryel.livraria.exception.PublisherException;
import com.gabryel.livraria.mapper.BookMapper;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.PublisherModel;
import com.gabryel.livraria.repository.BookRepository;
import com.gabryel.livraria.repository.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private PublisherRepository publisherRepository;

    @Transactional
    public BookResponseDto toCreate(BookRequestDto bookRequestDto){
        List<BookModel> bookModels = bookRepository.findByNameContainingIgnoreCase(bookRequestDto.book_name());
        if(!bookModels.isEmpty())
            throw new BookException("Book already exist", HttpStatus.CONFLICT.value(), "Conflict");
        BookModel bookModel = BookMapper.toModel(bookRequestDto);
        bookRepository.save(bookModel);
        return BookMapper.toDto(bookModel);
    }

    public List<BookResponseDto> toListAll(){
        List<BookModel> bookModels = bookRepository.findAll();
        if(bookModels.isEmpty())
            throw new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return bookModels.stream()
                .map(BookMapper::toDto)
                .toList();
    }

    public Book_AllResponseDto toFindById(UUID id_book){
        BookModel bookModel = bookRepository.findById(id_book)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return BookMapper.toListAllBooksDate(bookModel);
    }

    @Transactional
    public Book_PublisherResponseDto toSavePublisher(Book_PublisherRequestDto book_publisherRequestDto){
        BookModel bookModel = bookRepository.findById(book_publisherRequestDto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        PublisherModel publisherModel = publisherRepository.findById(book_publisherRequestDto.id_publisher())
                .orElseThrow(() -> new PublisherException("Publisher does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        if(bookModel.getPublisher() != null)
            throw new BookException("Book already has a publisher", HttpStatus.CONFLICT.value(), "Conflict");
        bookModel.savePublisher(publisherModel);
        return BookMapper.toSavePublisherBook(bookModel);
    }

    @Transactional
    public void toDeletePublisher(UUID id_book){
        BookModel bookModel = bookRepository.findById(id_book)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookModel.deletePublisher();
    }

    @Transactional
    public BookResponseDto toUpdateBook(UUID id_book, BookRequestDto bookRequestDto){
        BookModel bookModel = bookRepository.findById(id_book)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookModel.setName(bookRequestDto.book_name());
        bookModel.setPublicationDate(bookRequestDto.publicationDate());
        return BookMapper.toDto(bookModel);
    }

    @Transactional
    public void toDeleteBook(UUID id_book){
        BookModel bookModel = bookRepository.findById(id_book)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookRepository.delete(bookModel);
    }
}
