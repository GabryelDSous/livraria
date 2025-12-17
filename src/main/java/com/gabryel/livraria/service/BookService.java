package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.book.BookRequestDto;
import com.gabryel.livraria.dto.book.BookResponseDto;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

//    public BookResponseDto toCreate(BookRequestDto dto){
//        List<BookModel> models = bookRepository.findByNameContainingIgnoreCase(dto.getName());
//        if(!models.isEmpty())
//
//    }
}
