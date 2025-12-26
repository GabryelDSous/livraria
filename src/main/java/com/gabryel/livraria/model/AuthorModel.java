package com.gabryel.livraria.model;

import com.gabryel.livraria.exception.AuthorException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tb_author")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

//    ManyToMany
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "tb_author_book",
            joinColumns = @JoinColumn(name = "author_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private Set<BookModel> bookModels = new HashSet<>();

    public void saveBook(BookModel model){
        this.bookModels.add(model);
        model.getAuthor().add(this);
    }

    public void deleteBook(BookModel bookModel){
        this.bookModels.remove(bookModel);
        bookModel.getAuthor().remove(this);
    }
}
