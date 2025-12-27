package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksResponseDto;
import com.gabryel.livraria.dto.author.Author_BooksRequestDto;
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
    public AuthorResponseDto toCreate(AuthorRequestDto authorRequestDto){
        List<AuthorModel> authorModels = authorRepository.findByNameContainingIgnoreCase(authorRequestDto.author_name());
        if(!authorModels.isEmpty())
            throw new AuthorException("Author already exist", HttpStatus.CONFLICT.value(), "Conflict");
        AuthorModel authorModel = AuthorMapper.toModel(authorRequestDto);
        authorRepository.save(authorModel);
        return AuthorMapper.toDto(authorModel);
    }

    public List<AuthorResponseDto> toListAll(){
        List<AuthorModel> authorModels = authorRepository.findAll();
        authorModels.sort(Comparator.comparing(AuthorModel::getName));
        if(authorModels.isEmpty())
            throw new AuthorException("Authors does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return authorModels.stream()
                .map(AuthorMapper::toDto)
                .toList();
    }

    public Author_BooksResponseDto toFindById(UUID id_author){
        AuthorModel authorModel = authorRepository.findById(id_author)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return AuthorMapper.toSaveAuthorBook(authorModel);
    }

    @Transactional
    public Author_BooksResponseDto toSaveBooks(Author_BooksRequestDto author_booksRequestDto){
        AuthorModel authorModel = authorRepository.findById(author_booksRequestDto.id_author())
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        BookModel bookModel = bookRepository.findById(author_booksRequestDto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorModel.saveBook(bookModel);
        return AuthorMapper.toSaveAuthorBook(authorModel);
    }

    @Transactional
    public void toDeleteBook(Author_BooksRequestDto author_booksRequestDto){
        AuthorModel authorModel = authorRepository.findById(author_booksRequestDto.id_author())
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        BookModel bookModel = bookRepository.findById(author_booksRequestDto.id_book())
                .orElseThrow(() -> new BookException("Book does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorModel.deleteBook(bookModel);
    }

    @Transactional
    public AuthorResponseDto toUpdate(UUID id_author, AuthorRequestDto authorRequestDto){
        AuthorModel authorModel = authorRepository.findById(id_author)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorModel.setName(authorRequestDto.author_name());
        return AuthorMapper.toDto(authorModel);
    }

    @Transactional
    public void toDelete(UUID id_author){
        AuthorModel authorModel = authorRepository.findById(id_author)
                .orElseThrow(() -> new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        authorRepository.delete(authorModel);
    }
}
