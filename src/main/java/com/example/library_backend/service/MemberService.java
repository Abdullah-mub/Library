package com.example.library_backend.service;

import com.example.library_backend.Entity.Member;
import com.example.library_backend.dto.MemberDto;
import com.example.library_backend.repository.MembersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MembersRepository membersRepository;

    public MemberDto createMember(MemberDto memberDto){
        Member member = new Member();
        member.setMemberName(memberDto.getMemberName());
        member.setMemberEmail(memberDto.getMemberEmail());
        member.setMembershipdate(memberDto.getMembershipdate());
        Member save=  membersRepository.save(member);

        MemberDto dto =new MemberDto();
        dto.setId(save.getId());
        dto.setMemberName(save.getMemberName());
        dto.setMemberEmail(save.getMemberEmail());
        dto.setMembershipdate(save.getMembershipdate());
        return dto;
    }

    public List<MemberDto> getAllMembers(){
        List<Member> members = membersRepository.findAll();
        List<MemberDto> memberDtos = new ArrayList<>();
        for(Member member : members){
            MemberDto memberDto = new MemberDto();
            memberDto.setId(member.getId());
            memberDto.setMemberName(member.getMemberName());
            memberDto.setMemberEmail(member.getMemberEmail());
            memberDto.setMembershipdate(member.getMembershipdate());
            memberDtos.add(memberDto);
        }
        return memberDtos;
    }

    public MemberDto getMemberByName(String memberName){
        Member member = membersRepository.findByMemberName(memberName)
            .orElseThrow(() -> new RuntimeException("Member not found"));
        MemberDto memberDto = new MemberDto();
        memberDto.setId(member.getId());
        memberDto.setMemberName(member.getMemberName());
        memberDto.setMemberEmail(member.getMemberEmail());
        memberDto.setMembershipdate(member.getMembershipdate());
        return memberDto;
    }


    public MemberDto getMemberById(int id){
        Member member = membersRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Member not found with id: " + id));

        MemberDto memberDto = new MemberDto();
        memberDto.setId(member.getId());
        memberDto.setMemberName(member.getMemberName());
        memberDto.setMemberEmail(member.getMemberEmail());
        memberDto.setMembershipdate(member.getMembershipdate());
        return memberDto;
    }

    public MemberDto updateMember(MemberDto memberDto) {
        Member member = membersRepository.findById(memberDto.getId()).
                orElseThrow(()-> new IllegalArgumentException("Member not found" +  memberDto.getId()));
        member.setMemberName(memberDto.getMemberName());
        member.setMemberEmail(memberDto.getMemberEmail());
        member.setMembershipdate(memberDto.getMembershipdate());
        membersRepository.save(member);

        Member save = membersRepository.save(member);

        MemberDto dto =new MemberDto();

        dto.setId(save.getId());
        dto.setMemberName(save.getMemberName());
        dto.setMemberEmail(save.getMemberEmail());
        dto.setMembershipdate(save.getMembershipdate());
        return dto;
    }


    public void deleteMemberById(int id) {
        membersRepository.deleteById(id);
    }

    }
