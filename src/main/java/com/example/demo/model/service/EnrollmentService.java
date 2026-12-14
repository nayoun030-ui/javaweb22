package com.example.demo.model.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.model.domain.Enrollment;
import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.dto.Notification;
import com.example.demo.model.dto.SeatMessage;
import com.example.demo.model.repository.EnrollmentRepository;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;

@Service // [11주차] 단계 4 : 신청 서비스 — 여러 테이블을 한 번에 다루는 일은 서비스가 맡는다
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private MemberRepository memberRepository;
    @Autowired // [12주차] 실시간 메시지
    private ApplicationEventPublisher eventPublisher; // [12주차] 단계 3 : 이벤트 발행 (보내기는 커밋 뒤에 RealtimeNotifier 가)

    public List<Enrollment> findMine(String username) { // 내 신청 내역
        return enrollmentRepository.findByMember_UsernameOrderByIdDesc(username);
    }

    // 바구니의 모집글을 한 번에 신청 확정 : 모집글마다 ① 검사(SELECT) ② 신청 내역 INSERT ③ 신청 인원 UPDATE
    @Transactional // 단계 5 : 하나라도 실패하면 모두 취소 (롤백) — 없으면 앞의 save() 들이 이미 커밋되어 "일부만 신청"
    public int confirm(String username, Collection<Long> postIds) {
        if (postIds.isEmpty()) {
            throw new IllegalStateException("바구니가 비어 있습니다.");
        }
        Member member = memberRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException("회원이 존재하지 않습니다."));
        // [13주차 연습문제 ①] 잠그는 순서 : F,G 와 G,F 가 섞여 오면 서로의 잠금을 기다리다 교착 상태 (실측 30명 중 13 ~ 15명 500)
        //   → 모두 같은 순서(번호 순)로 잠그면 교착이 없다. 아래 for 문이 돌기 전에 postIds 를 정렬된 모음으로 바꿔 보세요. (힌트 : TreeSet)
        for (Long postId : postIds) {
            Post post = postRepository.findByIdForUpdate(postId) // [13주차] 단계 3 : 잠그고 읽는다 (다른 신청은 줄 서서 기다린다)
                    .orElseThrow(() -> new IllegalStateException("삭제된 모집글이 바구니에 있습니다."));
            if (!post.isRecruit()) { // [13주차] 단계 1 : API 는 화면(담기 버튼)을 거치지 않는다 → 서버에서 다시 검사
                throw new IllegalStateException("모집글이 아닙니다 : " + post.getTitle());
            }
            if (enrollmentRepository.existsByMemberAndPost(member, post)) {
                throw new IllegalStateException("이미 신청한 모집글입니다 : " + post.getTitle());
            }
            if (post.isFull()) { // 담을 때는 자리가 있었지만, 그사이 마감됐을 수 있다
                throw new IllegalStateException("정원이 마감되었습니다 : " + post.getTitle());
            }
            Enrollment enrollment = new Enrollment();
            enrollment.setMember(member);
            enrollment.setPost(post);
            enrollment.setCreatedAt(LocalDateTime.now());
            try {
                enrollmentRepository.save(enrollment); // ① INSERT 신청 내역
            } catch (DataIntegrityViolationException e) { // [13주차] 단계 4 : UNIQUE 위반 = 같은 신청이 동시에 들어왔다
                throw new IllegalStateException("이미 신청한 모집글입니다 : " + post.getTitle()); // → 롤백 · 409 · 바구니는 빨간 안내
            }

            post.setAppliedCount(post.getAppliedCount() + 1);
            postRepository.save(post); // ② UPDATE 신청 인원 + 1 (트랜잭션 안에서는 없어도 변경 감지로 UPDATE)

            // [12주차] 단계 2 에서는 여기서 messagingTemplate.convertAndSend(...) 로 바로 보냈다 → 롤백돼도 이미 나가는 "유령 메시지"
            eventPublisher.publishEvent(SeatMessage.from(post)); // [12주차] 단계 3 : 이벤트만 던진다 (커밋되면 RealtimeNotifier 가 보낸다)
            String writer = post.getAuthor().getUsername();
            if (!writer.equals(username)) { // [12주차] 단계 4 : 모집글 쓴 사람에게 알림 (내 글에 내가 신청하면 생략)
                eventPublisher.publishEvent(new Notification(writer,
                        member.getName() + "님이 '" + post.getTitle() + "' 에 신청했습니다. ("
                                + post.getAppliedCount() + "/" + post.getCapacity() + ")", post.getId()));
            }
        }
        return postIds.size();
    }

    // [11주차 연습문제 ①] 신청 취소 : 본인 신청만, 두 작업을 한 트랜잭션으로, save() 없이 변경 감지로 인원 - 1
    // [12주차 연습문제 ①] 취소도 실시간 : cancel() 끝에 이벤트 두 줄 — SeatMessage.from(post) + 글쓴이에게 "OO님이 '…' 신청을 취소했습니다."
}
