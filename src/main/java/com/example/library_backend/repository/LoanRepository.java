package com.example.library_backend.repository;

import com.example.library_backend.Entity.Loan;
import com.example.library_backend.Entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanRepository extends JpaRepository<Loan, Integer> {
    List<Loan> findByMember_MemberName(String memberName);

    Optional<Loan> findById(int id);

    Optional<Loan> findByMember_MemberNameAndBook_TitleAndReturndateIsNull(String memberName, String bookTitle);
}
