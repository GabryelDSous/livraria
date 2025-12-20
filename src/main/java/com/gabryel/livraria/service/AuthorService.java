package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.author.AuthorRequestDto;
import com.gabryel.livraria.dto.author.AuthorResponseDto;
import com.gabryel.livraria.exception.AuthorException;
import com.gabryel.livraria.mapper.AuthorMapper;
import com.gabryel.livraria.model.AuthorModel;
import com.gabryel.livraria.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Transactional
    public AuthorResponseDto toCreate(AuthorRequestDto dto){
        List<AuthorModel> models = authorRepository.findByNameContainingIgnoreCase(dto.getName());
        if(!models.isEmpty())
            throw new AuthorException("Author already exist", HttpStatus.CONFLICT.value(), "Conflict");
        AuthorModel model = AuthorMapper.toModel(dto);
        AuthorModel saved = authorRepository.save(model);
        return AuthorMapper.toDto(saved);
    }

    public List<AuthorResponseDto> toListAll(){
        List<AuthorModel> models = authorRepository.findAll();
        if(models.isEmpty())
            throw new AuthorException("Author does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return models.stream()
                .map(AuthorMapper::toDto)
                .toList();
    }

}
