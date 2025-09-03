package com.example.library_backend.controller;

import com.example.library_backend.dto.MemberDto;
import com.example.library_backend.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/member")
    public class MembersController {

    @Autowired
    public MemberService membersService;

        @PostMapping
        public ResponseEntity<MemberDto> createMember(@RequestBody MemberDto memberDto) {
            MemberDto createdMember = membersService.createMember(memberDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdMember);
        }


    @GetMapping
    public List<MemberDto> getAllMembers() {
        return membersService.getAllMembers();
    }


    @GetMapping("/{by-name}")
    public MemberDto getMemberByName(@PathVariable String memberName) {
        return membersService.getMemberByName(memberName);
    }


    @PutMapping("/{id}")
    public MemberDto updateMember(@PathVariable int id, @RequestBody MemberDto memberDto) {
        memberDto.setId(id);
        return membersService.updateMember(memberDto);
    }

    @DeleteMapping("/{id}")
    public void deleteMemberById(@PathVariable int id) {
        membersService.deleteMemberById(id);
    }
    }
