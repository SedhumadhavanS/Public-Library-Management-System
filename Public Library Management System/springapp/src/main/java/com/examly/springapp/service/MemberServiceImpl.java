package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository repo;

    public Member addMember(Member member) {
        return repo.save(member);
    }

    public List<Member> getAllMembers() {
        return repo.findAll();
    }

    public Member getMemberById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Member updateMember(Long id, Member member) {
        Member m = repo.findById(id).orElse(null);
        if (m != null) {
            m.setName(member.getName());
            m.setPhone(member.getPhone());
            m.setEmail(member.getEmail());
            return repo.save(m);
        }
        return null;
    }

    public List<Member> getMembersByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    public List<Member> getMembersByEmail(String email) {
        return repo.findByEmail(email);
    }
}
