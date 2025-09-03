package com.example.library_backend.repository;

import com.example.library_backend.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Integer> {
    public List<Book> getBooksByAuthor(String author);

    public List<Book> getBooksByTitle(String title);

    public Optional<Book> findByTitle(String title);

}
