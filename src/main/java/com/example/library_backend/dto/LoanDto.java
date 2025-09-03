package com.example.library_backend.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LoanDto {
    private int id;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private String memberName;
    private String bookTitle;
}
