package com.examly.springapp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByPhone(String phone);
    List<Member> findByEmail(String email);
}
