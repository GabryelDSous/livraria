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
    public CommentResponseDto toCreate(CommentRequestDto commentRequestDto){
        BookModel bookModel = bookRepository.findById(commentRequestDto.id_book())
                .orElseThrow(() -> new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        CommentModel commentModel = CommentMapper.toModel(commentRequestDto);
        commentModel.saveBook(bookModel);
        commentRepository.save(commentModel);
        return CommentMapper.toDto(commentModel);
    }

    public List<CommentResponseDto> toListAll(){
        List<CommentModel> commentModels = commentRepository.findAll();
        if(commentModels.isEmpty())
            throw new CommentException("no comments", HttpStatus.NO_CONTENT.value(), "Not Content");
        return commentModels.stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    public CommentResponseDto toFindById(UUID id_comment){
        CommentModel commentModel = commentRepository.findById(id_comment)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        return CommentMapper.toDto(commentModel);
    }

    public List<CommentResponseDto> toFindByName(String name_comment){
        List<CommentModel> commentModels = commentRepository.findByNameContainingIgnoreCase(name_comment);
        if(commentModels.isEmpty())
            throw new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found");
        return commentModels.stream()
                .map(CommentMapper::toDto)
                .toList();
    }

    @Transactional
    public CommentResponseDto toUpdateComment(UUID id_comment, Comment_UpdateRequestDto comment_updateRequestDto){
        CommentModel commentModel = commentRepository.findById(id_comment)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        commentModel.setComment(comment_updateRequestDto.comment());
        return CommentMapper.toDto(commentModel);
    }

    @Transactional
    public void toDeleteComment(UUID id_comment){
        CommentModel commentModel = commentRepository.findById(id_comment)
                .orElseThrow(() -> new CommentException("Comment does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        commentRepository.delete(commentModel);
    }
}
