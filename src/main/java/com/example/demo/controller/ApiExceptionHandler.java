package com.example.demo.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// API 오류 처리를 한 곳에 모으는 곳 (교안 : 7주차 연습문제 ② 에서 만드는 파일)
// annotations = RestController.class : JSON API 에만 적용 — 화면 컨트롤러(바구니 등)는 지금처럼 빨간 안내로 처리한다
// [7주차 연습문제 ②] AdminApiController 의 같은 try-catch (IllegalArgumentException → 400) 도 여기로 모아 보세요.
@RestControllerAdvice(annotations = RestController.class)
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalStateException.class) // [13주차] 단계 1 : 정원 마감 · 이미 신청 · 일반 글 → 409 Conflict
    public ResponseEntity<Map<String, String>> conflict(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
    }
}
