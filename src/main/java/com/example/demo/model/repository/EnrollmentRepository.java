package com.example.demo.model.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.domain.Enrollment;
import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;

@Repository // [11주차] 단계 4 : 신청 내역 리포지토리
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // 이미 신청했는지 : SELECT ... WHERE member_id = ? AND post_id = ? (있으면 true)
    boolean existsByMemberAndPost(Member member, Post post);

    // 내 신청 내역 (최근 신청이 위로) : ... JOIN member ... WHERE username = ? ORDER BY id DESC
    List<Enrollment> findByMember_UsernameOrderByIdDesc(String username);

    // [11주차 연습문제 ②] 삭제 정리 : 이 모집글 / 이 회원의 신청 내역이 하나라도 있는지 (외래 키 때문에 500 이 나기 전에 확인)
    boolean existsByPost(Post post);
    boolean existsByMember(Member member);
}
