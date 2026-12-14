-- [13주차] 동시성 테스트 SQL (교안의 ① ~ ⑤ 순서)
-- 교안 제공 파일이 없어 같은 역할로 직접 작성 · MySQL 8.0 · USE spring 상태에서 실행
USE spring;

-- ① 테스트 회원 user01 ~ user30 (비밀번호 1234 의 BCrypt 해시) — 이미 있으면 건너뛴다
INSERT INTO member (username, password, name, role)
WITH RECURSIVE n AS (SELECT 1 AS i UNION ALL SELECT i + 1 FROM n WHERE i < 30)
SELECT CONCAT('user', LPAD(i, 2, '0')),
       '$2a$10$xD9j8W/HjujZUvbOE/0Bjevo8hkHNxoSrwzV7fE05gpDNm8VL6Os2',
       CONCAT('테스트', LPAD(i, 2, '0')), 'USER'
FROM n
WHERE NOT EXISTS (SELECT 1 FROM member m WHERE m.username = CONCAT('user', LPAD(n.i, 2, '0')));

-- ② 모집글 D (정원 1) · E (정원 5) · F · G (정원 30, 연습문제용) — 글쓴이는 admin
INSERT INTO posts (title, content, capacity, applied_count, view_count, created_at, member_id)
SELECT t.title, '13주차 동시 신청 실험용 모집글입니다.', t.cap, 0, 0, NOW(), (SELECT id FROM member WHERE username = 'admin')
FROM (SELECT '[13주차] 선착순 D' AS title, 1 AS cap UNION ALL
      SELECT '[13주차] 선착순 E', 5 UNION ALL
      SELECT '[13주차] 선착순 F', 30 UNION ALL
      SELECT '[13주차] 선착순 G', 30) t
WHERE NOT EXISTS (SELECT 1 FROM posts p WHERE p.title = t.title);

SELECT id, title, capacity FROM posts WHERE title LIKE '[13주차] 선착순%' ORDER BY title; -- 실험 화면에 넣을 번호

-- ③ 확인 : 신청인원(applied_count) 과 실제 신청(enrollments) 이 같은지, 같은 사람이 두 번 들어갔는지
SELECT p.title AS 모집글, p.capacity AS 정원, p.applied_count AS 신청인원,
       COUNT(e.id) AS 실제신청,
       COUNT(e.id) - COUNT(DISTINCT e.member_id) AS 중복
FROM posts p LEFT JOIN enrollments e ON e.post_id = p.id
WHERE p.title LIKE '[13주차] 선착순%'
GROUP BY p.id ORDER BY p.title;

-- ④ 초기화 : 실험마다 신청 내역을 지우고 인원을 0 으로
DELETE e FROM enrollments e JOIN posts p ON p.id = e.post_id WHERE p.title LIKE '[13주차] 선착순%';
UPDATE posts SET applied_count = 0 WHERE title LIKE '[13주차] 선착순%';

-- ⑤ 단계 4 : UNIQUE 제약이 생겼는지 (member_id, post_id 두 줄이 나오면 성공)
SHOW INDEX FROM enrollments WHERE Non_unique = 0 AND Key_name <> 'PRIMARY';
