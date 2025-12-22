package com.gabryel.livraria.service;

import com.gabryel.livraria.dto.comment.CommentRequestDto;
import com.gabryel.livraria.dto.comment.CommentResponseDto;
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

import javax.xml.stream.events.Comment;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private BookRepository bookRepository;

    @Transactional
    public CommentResponseDto toCreate(CommentRequestDto dto){
        BookModel bookModel = bookRepository.findById(dto.getBook_id())
                .orElseThrow(() -> new BookException("Books does not exist", HttpStatus.NOT_FOUND.value(), "Not Found"));
        CommentModel model = CommentMapper.toModel(dto);
        model.setBookModel(bookModel);
        CommentModel saved = commentRepository.save(model);
        return CommentMapper.toDto(saved);
    }

    public List<CommentResponseDto> toListAll(){
        List<CommentModel> models = commentRepository.findAll();
        if(models.isEmpty())
            throw new CommentException("no comments", HttpStatus.NO_CONTENT.value(), "Not Content");
        return models.stream()
                .map(CommentMapper::toDto)
                .toList();
    }
}
