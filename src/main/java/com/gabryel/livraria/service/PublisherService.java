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
import java.util.UUID;

@Service
public class PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    @Transactional
    public PublisherResponseDto toCreate(PublisherRequestDto dto){
        List<PublisherModel> model = publisherRepository.findByNameContainingIgnoreCase(dto.name());
        if(!model.isEmpty())
            throw new PublisherException("Publisher already exists", HttpStatus.CONFLICT.value(), "Conflict");
        PublisherModel publisherModel = PublisherMapper.toModel(dto);
        PublisherModel saved = publisherRepository.save(publisherModel);
        return PublisherMapper.toDto(saved);
    }

    public List<PublisherResponseDto> toListAll(){
        List<PublisherModel> models = publisherRepository.findAll();
        if(models.isEmpty())
            throw new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found");
        return models.stream()
                .map(PublisherMapper::toDto)
                .toList();
    }

    public PublisherResponseDto toFindById(UUID id){
        PublisherModel model = publisherRepository.findById(id)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return PublisherMapper.toDto(model);
    }

    @Transactional
    public PublisherResponseDto toUpdatePublisher(UUID id, PublisherRequestDto requestDto){
        PublisherModel model = publisherRepository.findById(id)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        model.setName(requestDto.name());
        return PublisherMapper.toDto(model);
    }

    @Transactional
    public void toDeletePublisher(UUID id){
        PublisherModel model = publisherRepository.findById(id)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        publisherRepository.delete(model);
    }
}
