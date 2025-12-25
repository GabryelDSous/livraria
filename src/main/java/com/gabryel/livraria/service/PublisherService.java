package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.exception.PublisherException;
import com.gabryel.livraria.mapper.PublisherMapper;
import com.gabryel.livraria.model.PublisherModel;
import com.gabryel.livraria.repository.PublisherRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    @Transactional
    public PublisherResponseDto toCreate(PublisherRequestDto dto){
        List<PublisherModel> model = publisherRepository.findByNameContainingIgnoreCase(dto.name());
        if(!model.isEmpty())
            throw new PublisherException("Publisher with name: '" + dto.name() + "' already exists", HttpStatus.CONFLICT.value(), "Conflict");
        PublisherModel publisherModel = PublisherMapper.toModel(dto);
        PublisherModel saved = publisherRepository.save(publisherModel);
        return PublisherMapper.toDto(saved);
    }

    public List<PublisherResponseDto> toListAll(){
        List<PublisherModel> models = publisherRepository.findAll();
        if(models.isEmpty())
            throw new PublisherException("Publisher does not exists", HttpStatus.CONFLICT.value(), "Conflict");
        return models.stream()
                .map(PublisherMapper::toDto)
                .toList();
    }

}
