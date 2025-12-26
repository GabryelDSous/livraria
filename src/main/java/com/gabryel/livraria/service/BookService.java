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
    public BookResponseDto toCreate(BookRequestDto dto){
        List<BookModel> models = bookRepository.findByNameContainingIgnoreCase(dto.name());
        if(!models.isEmpty())
            throw new BookException("Book already exist", HttpStatus.CONFLICT.value(), "Conflict");
        BookModel book = BookMapper.toModel(dto);
        BookModel saved = bookRepository.save(book);
        return BookMapper.toDto(saved);
    }

    public List<BookResponseDto> toListAll(){
        List<BookModel> models = bookRepository.findAll();
        if(models.isEmpty())
            throw new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return models.stream()
                .map(BookMapper::toDto)
                .toList();
    }

    public Book_AllResponseDto toFindById(UUID id){
        BookModel model = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return BookMapper.toListAllBooksDate(model);
    }

    @Transactional
    public Book_PublisherResponseDto toSavePublisher(Book_PublisherRequestDto dto){
        BookModel bookModel = bookRepository.findById(dto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        PublisherModel publisherModel = publisherRepository.findById(dto.id_publisher())
                .orElseThrow(() -> new PublisherException("Publisher does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookModel.savePublisher(publisherModel);
        return BookMapper.toSavePublisherBook(bookModel);
    }

    @Transactional
    public void toDeletePublisher(UUID id_bool){
        BookModel bookModel = bookRepository.findById(id_bool)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookModel.deletePublisher();
    }

    @Transactional
    public BookResponseDto toUpdateBook(UUID id, BookRequestDto dto){
        BookModel model = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        model.setName(dto.name());
        model.setName(dto.name());
        return BookMapper.toDto(model);
    }

    @Transactional
    public void toDeleteBook(UUID id){
        BookModel model = bookRepository.findById(id)
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        bookRepository.delete(model);
    }
}
