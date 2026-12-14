package com.example.demo.model.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.dto.PostForm;
import com.example.demo.model.repository.EnrollmentRepository;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;

@Service // 게시판 서비스
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired // [11주차 연습문제 ②] 신청 내역 확인
    private EnrollmentRepository enrollmentRepository;

    @Autowired // [11주차] 단계 2 : 업로드 파일 저장소
    private FileStore fileStore;

    public List<Post> findAll() { // 전체 목록 (최신 글이 위로) — 9주차 (10주차부터는 findPage 사용)
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public static final int PAGE_SIZE = 10; // [10주차] 한 페이지에 보여 줄 글 수

    // [10주차] 단계 1 · 2 : 페이지 목록 + 검색 (page 는 0 부터, 검색어가 없으면 전체)
    // [10주차 연습문제 ②] type : "writer" 면 작성자 이름으로, 그 밖에는 제목+내용으로 검색
    public Page<Post> findPage(String keyword, String type, int page) {
        PageRequest pageable = pageRequest(page);
        if (keyword == null || keyword.isBlank()) { // 앞이 true 면 뒤를 실행하지 않음 (null 안전)
            return postRepository.findAll(pageable); // SELECT ... ORDER BY id DESC LIMIT 10 OFFSET page*10
        }
        if ("writer".equals(type)) { // 상수를 앞에 → type 이 null 이어도 안전
            return postRepository.searchByWriter(keyword.trim(), pageable); // posts JOIN member
        }
        return postRepository.search(keyword.trim(), pageable); // 검색 결과도 10개씩
    }

    private PageRequest pageRequest(int page) {
        return PageRequest.of(Math.max(page, 0), PAGE_SIZE, // ?page=-1 같은 이상한 값 → 0
                              Sort.by(Sort.Direction.DESC, "id")); // 최신 글이 위로
    }

    // [11주차] 단계 3 : 바구니에 담긴 글들 (번호 목록으로 한 번에) : SELECT ... WHERE id IN (?, ?, ?)
    public List<Post> findAllById(Collection<Long> ids) {
        return postRepository.findAllById(ids);
    }

    public Post findById(Long id) { // 글 1개 (없으면 404 → templates/error/404.html)
        return postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "글이 존재하지 않습니다."));
    }

    // [9주차 연습문제 ①] 조회수 : 상세를 열 때마다 viewCount + 1
    // @Transactional → 메서드가 끝날 때 바뀐 값을 JPA 가 알아서 UPDATE (save() 없이 변경 감지)
    @Transactional
    public Post read(Long id) {
        Post post = findById(id); // 없는 글 → 404 그대로
        post.setViewCount(post.getViewCount() + 1);
        return post;
    }

    // [9주차 연습문제 ②] + [10주차 연습문제 ①] 내가 쓴 글 : 로그인한 사람의 글만, 최신 글이 위로, 10개씩
    public Page<Post> findMyPage(String username, int page) {
        return postRepository.findByAuthor_Username(username, pageRequest(page));
    }

    public Post write(PostForm form, String username) { // 글쓰기 : ① 검사 → ② 작성자 찾기 → ③ 저장
        validate(form);
        Member author = memberRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));
        Post post = new Post();
        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setAuthor(author); // 작성자는 화면이 아니라 서버가 정한다
        post.setCreatedAt(LocalDateTime.now());
        post.setCapacity(form.getCapacity()); // [11주차] 단계 1 : 정원 (비우면 null = 일반 글)
        post.setPosterFile(fileStore.save(form.getPoster())); // [11주차] 단계 2 : 포스터 저장 → 파일 이름 (없으면 null)
        return postRepository.save(post); // INSERT (id 없음)
    }

    public Post findForEdit(Long id) { // 수정 화면에 보여 줄 글 (본인 글만)
        Post post = findById(id);
        checkWriter(post); // ★ 본인 확인 : 주소창에 /board/2/edit 를 쳐도 서버가 막는다
        return post;
    }

    public Post edit(Long id, PostForm form) { // 글 수정 (findForEdit 를 부르므로 자동으로 본인 확인)
        Post post = findForEdit(id);
        validate(form);
        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setUpdatedAt(LocalDateTime.now()); // 수정 시간 기록
        return postRepository.save(post); // id 가 있으니 UPDATE
    }

    public void delete(Long id) { // 글 삭제 (본인 또는 관리자)
        Post post = findById(id);
        if (!isAdmin()) checkWriter(post); // ★ 관리자는 누구 글이든 삭제 가능 (규칙 위반 글 정리)
        // [11주차 연습문제 ②] 신청자가 있는 모집글은 막는다 (댓글처럼 cascade 로 같이 지우면 신청한 사람 몰래 사라진다)
        if (enrollmentRepository.existsByPost(post)) {
            throw new IllegalStateException("신청자가 있는 모집글은 삭제할 수 없습니다.");
        }
        postRepository.delete(post); // DELETE (댓글은 cascade 로 함께)
        fileStore.delete(post.getPosterFile()); // [11주차 연습문제 ②] 포스터 파일도 삭제 (DB 에서 지운 뒤에)
    }

    private void validate(PostForm form) { // 빈 값 검사 (5주차 회원가입과 같은 방식)
        // [11주차] 단계 1 : 모집 인원은 1~100명 (화면의 min/max 는 우회 가능 → 서버가 막는다)
        if (form.getCapacity() != null && (form.getCapacity() < 1 || form.getCapacity() > 100)) {
            throw new IllegalArgumentException("모집 인원은 1~100명으로 입력하세요.");
        }
        if (form.getTitle() == null || form.getTitle().isBlank()
                || form.getContent() == null || form.getContent().isBlank()) {
            throw new IllegalArgumentException("제목과 내용을 모두 입력하세요.");
        }
        if (form.getTitle().trim().length() > 100) {
            throw new IllegalArgumentException("제목은 100자까지 입력할 수 있습니다.");
        }
    }

    private void checkWriter(Post post) { // 로그인한 사람이 글쓴이인지 → 아니면 403
        String loginUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!post.getAuthor().getUsername().equals(loginUsername)) {
            throw new AccessDeniedException("본인이 쓴 글만 수정·삭제할 수 있습니다.");
        }
    }

    private boolean isAdmin() { // 로그인한 사람이 관리자(ROLE_ADMIN)인지
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
