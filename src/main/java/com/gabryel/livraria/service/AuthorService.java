package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.exception.AuthorException;
import com.gabryel.livraria.mapper.AuthorMapper;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public AuthorResponseDto toCreate(AuthorRequestDto dto){
        List<AuthorModel> models = authorRepository.findByNameContainingIgnoreCase(dto.getName());
        if(!models.isEmpty())
            throw new AuthorException("Author aready exist", HttpStatus.CONFLICT.value(), "Conflict");
        AuthorModel model = AuthorMapper.toModel(dto);
        AuthorModel saved = authorRepository.save(model);
        return AuthorMapper.toDto(saved);
    }

}
