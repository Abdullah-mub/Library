package com.example.library_backend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookDto {
    private int id;
    private String title;
    private String author;
    private String ispn;
    private LocalDate publisheddate;
    private int availablecopies;
}
