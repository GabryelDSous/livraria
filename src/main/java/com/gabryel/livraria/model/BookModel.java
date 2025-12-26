package com.gabryel.livraria.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tb_book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private LocalDate publicationDate;

//    ManyToOne
    @ManyToOne(fetch = FetchType.LAZY) // optional = true
    @JoinColumn(name = "publisher_id") // nullable = true
    private PublisherModel publisher;

//    @ManyToMany
    @ManyToMany(mappedBy = "bookModels", fetch = FetchType.LAZY)
    private Set<AuthorModel> author = new HashSet<>();

//    @OneToMany
    @OneToMany(mappedBy = "bookModel")
    private Set<CommentModel> comment = new HashSet<>();

    public void savePublisher(PublisherModel model){
        this.publisher = model;
        model.getBookModels().add(this);
    }
    public void deletePublisher(){
        if(this.publisher != null){
            this.getPublisher().getBookModels().remove(this);
            this.publisher = null;
        }
    }
}
