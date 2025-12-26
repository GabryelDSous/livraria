package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
import com.gabryel.livraria.dto.comment.Comment_UpdateRequestDto;
import com.gabryel.livraria.exception.BookException;
import com.gabryel.livraria.exception.CommentException;
import com.gabryel.livraria.mapper.CommentMapper;
import com.gabryel.livraria.model.BookModel;
import com.gabryel.livraria.model.CommentModel;
import com.gabryel.livraria.repository.BookRepository;
import com.gabryel.livraria.repository.CommentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private BookRepository bookRepository;

    @Transactional
    public CommentResponseDto toCreate(CommentRequestDto dto){
        BookModel bookModel = bookRepository.findById(dto.bookId())
                .orElseThrow(() -> new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        CommentModel model = CommentMapper.toModel(dto);
        model.saveBook(bookModel);
        return CommentMapper.toDto(model);
    }

    public List<CommentResponseDto> toListAll(){
        List<CommentModel> models = commentRepository.findAll();
        if(models.isEmpty())
            throw new CommentException("no comments", HttpStatus.NO_CONTENT.value(), "Not Content");
        return models.stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    public CommentResponseDto toFindById(UUID id){
        CommentModel model = commentRepository.findById(id)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return CommentMapper.toDto(model);
    }

    public List<CommentResponseDto> toFindByName(String name){
        List<CommentModel> model = commentRepository.findByNameContainingIgnoreCase(name);
        if(model.isEmpty())
            throw new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return model.stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    @Transactional
    public CommentResponseDto toUpdateComment(UUID id, Comment_UpdateRequestDto requestDto){
        CommentModel commentModel = commentRepository.findById(id)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        commentModel.setComment(requestDto.comment());
        return CommentMapper.toDto(commentModel);
    }

    @Transactional
    public void toDeleteComment(UUID id){
        CommentModel commentModel = commentRepository.findById(id)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        commentRepository.delete(commentModel);
    }
}
