package com.example.library_backend.service;

import com.example.library_backend.Entity.Book;
import com.example.library_backend.Entity.Loan;
import com.example.library_backend.Entity.Member;
import com.example.library_backend.dto.LoanDto;
import com.example.library_backend.repository.BookRepository;
import com.example.library_backend.repository.LoanRepository;
import com.example.library_backend.repository.MembersRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private MembersRepository membersRepository;

    public List<LoanDto> getAllLoan(){
        List<Loan> loans = loanRepository.findAll();
        List<LoanDto> loanDtos = new ArrayList<>();
        for (Loan loan : loans) {
            LoanDto loanDto = new LoanDto();
            loanDto.setId(loan.getId());
            loanDto.setLoanDate(loan.getLoandate());
            loanDto.setReturnDate(loan.getReturndate());
            loanDto.setBookTitle(loan.getBook().getTitle());
            loanDto.setMemberName(loan.getMember().getMemberName());
            loanDtos.add(loanDto);
        }
        return loanDtos;
    }

    public List<LoanDto> getLoanByMemberName(String memberName) {
        List<Loan> loans = loanRepository.findByMember_MemberName(memberName);
        if (loans.isEmpty()) {
            throw new EntityNotFoundException("No loans found for member: " + memberName);
        }

        List<LoanDto> loanDtos = new ArrayList<>();
        for (Loan loan : loans) {
            LoanDto dto = new LoanDto();
            dto.setId(loan.getId());
            dto.setLoanDate(loan.getLoandate());
            dto.setReturnDate(loan.getReturndate());
            dto.setMemberName(loan.getMember().getMemberName());
            dto.setBookTitle(loan.getBook().getTitle());
            loanDtos.add(dto);
        }
        return loanDtos;
    }

    public LoanDto createLoan(LoanDto loanDto){
        Loan loan = new Loan();
        Member member = membersRepository.findByMemberName(loanDto.getMemberName())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Book book = bookRepository.findByTitle(loanDto.getBookTitle())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        if(book.getAvailablecopies()<=0){
            throw new RuntimeException("Book has no available copies");
        }

        book.setAvailablecopies(book.getAvailablecopies()-1);

        loan.setBook(book);
        loan.setMember(member);
        loan.setLoandate(loanDto.getLoanDate());
        loan.setReturndate(loanDto.getReturnDate());

        Loan save =  loanRepository.save(loan);

        LoanDto loanDto1 = new LoanDto();
        loanDto1.setId(save.getId());
        loanDto1.setBookTitle(save.getBook().getTitle());
        loanDto1.setMemberName(save.getMember().getMemberName());
        loanDto1.setLoanDate(save.getLoandate());
        loanDto1.setReturnDate(save.getReturndate());
        return loanDto1;
    }


    public LoanDto returnLoanByMemberNameAndBookTitle(LoanDto loanDto) {

        Loan loan = loanRepository.findByMember_MemberNameAndBook_TitleAndReturndateIsNull(loanDto.getMemberName(),  loanDto.getBookTitle())
                .orElseThrow(() -> new EntityNotFoundException("No active loan found for this member and book"));

        loan.setReturndate(LocalDate.now());

        Book book = loan.getBook();
        book.setAvailablecopies(book.getAvailablecopies() + 1);
        bookRepository.save(book);

        loanRepository.save(loan);

        LoanDto returnedDto = new LoanDto();
        returnedDto.setId(loan.getId());
        returnedDto.setMemberName(loan.getMember().getMemberName());
        returnedDto.setBookTitle(loan.getBook().getTitle());
        returnedDto.setLoanDate(loan.getLoandate());
        returnedDto.setReturnDate(loan.getReturndate());

        return returnedDto;
    }


    public LoanDto updateLoan(LoanDto loanDto){
       Loan loan = loanRepository.findById(loanDto.getId())
               .orElseThrow(() -> new RuntimeException("Loan not found" +  loanDto.getId()));
        Member member = membersRepository.findByMemberName(loanDto.getMemberName())
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Book book = bookRepository.findByTitle(loanDto.getBookTitle())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        loan.setBook(book);
        loan.setMember(member);
        loan.setLoandate(loanDto.getLoanDate());
        loan.setReturndate(loanDto.getReturnDate());
        Loan save =  loanRepository.save(loan);

        LoanDto loanDto1 = new LoanDto();
        loanDto1.setId(save.getId());
        loanDto1.setBookTitle(save.getBook().getTitle());
        loanDto1.setMemberName(save.getMember().getMemberName());
        loanDto1.setLoanDate(save.getLoandate());
        loanDto1.setReturnDate(save.getReturndate());
        return loanDto1;
    }

    public void deleteLoan(int loanId){
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + loanId));
        loanRepository.delete(loan);    }

}
