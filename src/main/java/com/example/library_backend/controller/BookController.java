package com.example.library_backend.controller;


import com.example.library_backend.dto.BookDto;
import com.example.library_backend.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<BookDto> getAllBooks(){
        return bookService.getAll();
    }


    @GetMapping("/by-author/{author}")
    public List <BookDto> getBookByAuthor(@PathVariable String author){
        return bookService.getBooksByAuthor(author);
    }

    @GetMapping("/by-title/{title}")
    public List <BookDto> getBooksByTitle(@PathVariable String title){
        return bookService.getBooksByTitle(title);
    }


    @PostMapping
    public ResponseEntity<BookDto> createBook(@RequestBody BookDto bookDto){
        BookDto created = bookService.createBook(bookDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public BookDto updateBook(@PathVariable int id, @RequestBody BookDto bookDto){
        bookDto.setId(id);
        return bookService.updateBook(bookDto);
    }

    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable int id){
        bookService.deleteBook(id);
    }

}
