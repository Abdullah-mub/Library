package com.example.library_backend.repository;

import com.example.library_backend.Entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MembersRepository extends JpaRepository<Member, Integer> {
    Optional<Member> findByMemberName(String memberName);
}
