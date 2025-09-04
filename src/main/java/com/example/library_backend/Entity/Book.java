package com.example.library_backend.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

//ASD
//ASD
//ASD


@Getter
@Setter
@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id", nullable = false)
    private Integer id;

    @Column(name = "title", nullable = false, length = Integer.MAX_VALUE)
    private String title;

    @Column(name = "author", nullable = false, length = Integer.MAX_VALUE)
    private String author;

    @Column(name = "ispn", nullable = false, length = Integer.MAX_VALUE)
    private String ispn;

    @Column(name = "publisheddate", nullable = false)
    private LocalDate publisheddate;

    @Column(name = "availablecopies", nullable = false)
    private Integer availablecopies;

    @OneToMany(mappedBy = "book")
    private Set<Loan> loans = new LinkedHashSet<>();

}