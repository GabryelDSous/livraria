package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.book.*;
import com.gabryel.livraria.exception.AuthorException;
import com.gabryel.livraria.exception.BookException;
import com.gabryel.livraria.mapper.BookMapper;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.repository.AuthorRepository;
import com.gabryel.livraria.repository.BookRepository;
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
    private AuthorRepository authorRepository;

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
                .orElseThrow(() -> new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return BookMapper.toListAllBooksDate(model);
    }

//    public

}
