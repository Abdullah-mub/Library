package com.example.library_backend.controller;

import com.example.library_backend.dto.LoanDto;
import com.example.library_backend.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loan")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @GetMapping
    public List<LoanDto> getLoans(){
        return loanService.getAllLoan();
    }


    @PostMapping
    public LoanDto createLoan(@RequestBody LoanDto loanDto){
        return loanService.createLoan(loanDto);
    }


    @GetMapping("/{memberName}")
    public List<LoanDto> getloanByMemberName(@PathVariable String memberName){
        return loanService.getLoanByMemberName(memberName);
    }

    @PutMapping("/{id}")
    public LoanDto updateLoan(@PathVariable int id, @RequestBody LoanDto loanDto){
        loanDto.setId(id);
        return  loanService.updateLoan(loanDto);
    }

    @DeleteMapping("/{id}")
    public void deleteLoanById(@PathVariable int id){
        loanService.deleteLoan(id);
    }

}
