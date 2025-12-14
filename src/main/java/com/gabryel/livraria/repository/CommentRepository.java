package com.gabryel.livraria.repository;

import com.gabryel.livraria.model.CommentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CommentRepository extends JpaRepository<CommentModel, UUID> {
    List<CommentModel> findByCommentContainingIgnoreCase(String name);
}
