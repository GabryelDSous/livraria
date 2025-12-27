package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.publisher.PublisherRequestDto;
import com.gabryel.livraria.dto.publisher.PublisherResponseDto;
import com.gabryel.livraria.dto.publisher.Publisher_BookResponseDto;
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
    public PublisherResponseDto toCreate(PublisherRequestDto publisherRequestDto){
        List<PublisherModel> publisherModels = publisherRepository.findByNameContainingIgnoreCase(publisherRequestDto.publisher_name());
        if(!publisherModels.isEmpty())
            throw new PublisherException("Publisher already exists", HttpStatus.CONFLICT.value(), "Conflict");
        PublisherModel publisherModel = PublisherMapper.toModel(publisherRequestDto);
        publisherRepository.save(publisherModel);
        return PublisherMapper.toDto(publisherModel);
    }

    public List<PublisherResponseDto> toListAll(){
        List<PublisherModel> publisherModels = publisherRepository.findAll();
        if(publisherModels.isEmpty())
            throw new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found");
        return publisherModels.stream()
                .map(PublisherMapper::toDto)
                .toList();
    }

    public Publisher_BookResponseDto toFindById(UUID id_publisher){
        PublisherModel publisherModel = publisherRepository.findById(id_publisher)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return PublisherMapper.toListPublisherBooks(publisherModel);
    }

    @Transactional
    public PublisherResponseDto toUpdatePublisher(UUID id_publisher, PublisherRequestDto publisherRequestDto){
        PublisherModel model = publisherRepository.findById(id_publisher)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        model.setName(publisherRequestDto.publisher_name());
        return PublisherMapper.toDto(model);
    }

    @Transactional
    public void toDeletePublisher(UUID id_publisher){
        PublisherModel model = publisherRepository.findById(id_publisher)
                .orElseThrow(() -> new PublisherException("Publisher does not exists", HttpStatus.NOT_FOUND.value(), "Not Found"));
        publisherRepository.delete(model);
    }
}
