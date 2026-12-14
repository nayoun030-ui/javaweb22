package com.example.demo.controller;

import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.domain.Member;
import com.example.demo.model.dto.MemberForm;
import com.example.demo.model.dto.MemberResponse;
import com.example.demo.model.dto.RoleRequest;
import com.example.demo.model.service.MemberService;

@RestController // 관리자 회원 관리 API (JSON)
@RequestMapping("/api/admin/members") // 주소는 하나, 할 일은 HTTP 메서드로 구분
public class AdminApiController {

    @Autowired
    MemberService memberService;

    @GetMapping // 회원 목록 : GET /api/admin/members , [7주차 연습문제 ①] 검색 : ?keyword=student
    public List<MemberResponse> list(@RequestParam(required = false) String keyword) { // 없으면 null → 전체
        List<Member> members = memberService.search(keyword);
        return members.stream().map(MemberResponse::from).toList(); // 엔티티 목록 → DTO 목록
    }

    @GetMapping("/{id}") // 회원 1명 : GET /api/admin/members/3
    public ResponseEntity<MemberResponse> get(@PathVariable Long id) {
        return memberService.findById(id)
                .map(member -> ResponseEntity.ok(MemberResponse.from(member))) // 있으면 200 OK
                .orElse(ResponseEntity.notFound().build()); // 없으면 404
    }

    // [7주차 연습문제 ②] 아래 3개 메서드에 반복되던 try-catch 를 지우고 ApiExceptionHandler 한 곳으로 모았다
    //   IllegalArgumentException 이 밖으로 던져지면 → ApiExceptionHandler.badRequest() → 400 {"error": ...} (응답은 전과 똑같다)

    @PostMapping // 회원 등록 : POST /api/admin/members (본문 JSON → MemberForm)
    public ResponseEntity<?> create(@RequestBody MemberForm form) {
        Member saved = memberService.signup(form); // 5주차 회원가입 로직 재사용 (BCrypt) · 중복 아이디, 빈 값 → 400
        return ResponseEntity
                .created(URI.create("/api/admin/members/" + saved.getId())) // 201 + Location
                .body(MemberResponse.from(saved));
    }

    @PatchMapping("/{id}/role") // 권한 변경 : PATCH /api/admin/members/3/role {"role":"ADMIN"}
    public ResponseEntity<?> changeRole(@PathVariable Long id, @RequestBody RoleRequest request) {
        Member member = memberService.changeRole(id, request.role()); // 허용되지 않는 권한, 없는 회원, 본인 → 400
        return ResponseEntity.ok(MemberResponse.from(member)); // 200 OK + 바뀐 회원
    }

    @DeleteMapping("/{id}") // 회원 삭제 : DELETE /api/admin/members/3
    public ResponseEntity<?> delete(@PathVariable Long id) {
        memberService.deleteMember(id); // 없는 회원, 본인, 글·댓글 있는 회원 → 400
        return ResponseEntity.noContent().build(); // 204 No Content (돌려줄 본문 없음)
    }
}
