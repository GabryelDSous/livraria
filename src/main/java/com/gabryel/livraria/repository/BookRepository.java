package com.gabryel.livraria.repository;

import com.gabryel.livraria.model.BookModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<BookModel, UUID> {
    List<BookModel> findByNameContainingIgnoreCase(String name);
    List<BookModel> findByPublicationDate(LocalDate date);
}
