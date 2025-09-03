package com.example.library_backend.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class MemberDto {
    private int id;
    private String memberName;
    private String memberEmail;
    private LocalDate membershipdate;

}
