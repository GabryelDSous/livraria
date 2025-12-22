package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.dto.author.Author_Books_RequestDto;
import com.gabryel.livraria.exception.AuthorException;
import com.gabryel.livraria.exception.BookException;
import com.gabryel.livraria.mapper.AuthorMapper;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.repository.AuthorRepository;
import com.gabryel.livraria.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;

    @Transactional
    public AuthorResponseDto toCreate(AuthorRequestDto dto){
        List<AuthorModel> models = authorRepository.findByNameContainingIgnoreCase(dto.getName());
        if(!models.isEmpty())
            throw new AuthorException("Author with name: '" + dto.getName() + "' already exist", HttpStatus.CONFLICT.value(), "Conflict");
        AuthorModel model = AuthorMapper.toModel(dto);
        AuthorModel saved = authorRepository.save(model);
        return AuthorMapper.toDto(saved);
    }

    public List<AuthorResponseDto> toListAll(){
        List<AuthorModel> models = authorRepository.findAll();
        models.sort(Comparator.comparing(AuthorModel::getName));
        if(models.isEmpty())
            throw new AuthorException("Authors does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return models.stream()
                .map(AuthorMapper::toDto)
                .toList();
    }

    public Author_BooksResponseDto toFindById(UUID id){
        AuthorModel model = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return AuthorMapper.toAuthorBook(model);
    }

    @Transactional
    public Author_BooksResponseDto toSaveBooks(Author_Books_RequestDto dto){
        AuthorModel authorModel = authorRepository.findById(dto.id_author())
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        BookModel bookModel = bookRepository.findById(dto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorModel.saveBook(bookModel);
        AuthorModel saved = authorRepository.save(authorModel);
        return AuthorMapper.toAuthorBook(saved);
    }

    @Transactional
    public void toDeleteBook(Author_Books_RequestDto dto){
        AuthorModel authorModel = authorRepository.findById(dto.id_author())
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        BookModel bookModel = bookRepository.findById(dto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorModel.deleteBook(bookModel);
    }

    @Transactional
    public AuthorResponseDto toUpdate(UUID id, AuthorRequestDto dto){
        AuthorModel model = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        model.setName(dto.getName());
        return AuthorMapper.toDto(model);
    }

    @Transactional
    public void toDelete(UUID id){
        AuthorModel model = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorRepository.delete(model);
    }
}
