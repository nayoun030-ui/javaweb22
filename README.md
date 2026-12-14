# 자바웹프로그래밍(2) 개인 실습 포트폴리오

Spring Boot 기반 개인 포트폴리오 웹 사이트 — 주차별 실습 결과를 계속 업데이트합니다.
각 주차는 **캡처 → 배운 내용 → 어려웠던 점 → 해결 방법 → 앞으로 해 볼 것 → 소스 코드** 순서로 정리했습니다.

## 개발 환경
| 항목 | 버전 |
|---|---|
| Spring Boot | 4.1.2 (Maven, Jar) |
| Java | 25 |
| View | Thymeleaf (+ Spring Security extras) |
| DB | MySQL 8.0 + Spring Data JPA |
| 실시간 | WebSocket + STOMP |
| 디자인 | Figma (와이어프레임 초안 v1 · 컬러 시안 v1) |
| IDE | VS Code (Extension Pack for Java, Spring Boot Extension Pack) |

## 실행 방법
1. MySQL 에 `spring` 데이터베이스 생성 : `create database spring;`
2. `src/main/resources/application-secret.properties` 파일을 직접 만든다. (GitHub 에는 올라가지 않음)
   ```properties
   spring.datasource.username=root
   spring.datasource.password=본인_비밀번호
   ```
3. `DemoApplication.java` 실행 (Ctrl + F5) → http://localhost:8080

## 한눈에 보기
| 주차 | 실습 | 연습문제 |
|---|---|---|
| [2주차](#2주차--개발환경-설정-및-테스트) | ✅ 스프링 부트 개발환경, 테스트 완료 | ✅ URL 맵핑과 컨트롤러 추가하기 |
| [3주차](#3주차--포트폴리오-작성하기-프론트) | ✅ 포트폴리오 작성하기 완료 | ✅ 포트폴리오 수정하기 (서비스 상세 3개) |
| [4주차](#4주차--데이터베이스-연동-및-테스트) | ✅ 데이터베이스 연동 완료 | ✅ 사용자 정보 수정 및 출력하기 |
| [5주차](#5주차--로그인--로그아웃-및-암호화) | ✅ 로그인/로그아웃, 암호화 완료 | ✅ 로그인 상태 유지 · 비밀번호 확인 |
| [6주차](#6주차--권한-관리-및-관리자-페이지) | ✅ 권한(ROLE) 접근 제어 완료 | ✅ 관리자 보호 & MANAGER 권한 |
| [7주차](#7주차--rest-api와-json) | ✅ 회원 관리 REST API 완료 | ✅ 회원 검색 API & 오류 처리 한 곳에 모으기 |
| 8주차 | 중간고사 | — |
| [9주차](#9주차--게시판-crud와-본인-확인) | ✅ 게시판(CRUD) + 본인 확인 완료 | ✅ 조회수 & 내가 쓴 글 모아 보기 |
| [10주차](#10주차--페이징-검색과-댓글) | ✅ 페이징 + 검색 + 댓글 완료 | ✅ 내가 쓴 글 페이징 · 작성자 검색 |
| [11주차](#11주차--파일-업로드--신청-바구니와-트랜잭션) | ✅ 파일 업로드 + 신청 바구니 + 트랜잭션 완료 | ✅ 신청 취소 & 신청자가 있는 모집글 삭제 정리 |
| [12주차](#12주차--websocket-실시간-알림) | ✅ WebSocket 실시간 알림 완료 | ✅ 신청 취소도 실시간 & 댓글 알림 |
| [13주차](#13주차--동시성-제어와-선착순-신청) | ✅ 동시성 제어 + 선착순 신청 완료 | ✅ 잠그는 순서 & Postman 동시 요청 |
| [디자인](#화면-디자인-통일-피그마--코드) | ✅ 피그마 와이어프레임 v1 → 전체 화면 | — |

---

## 2주차 · 개발환경 설정 및 테스트
<p><img src="docs/images/w02-hello.jpg" width="49%" alt="hello 페이지"> <img src="docs/images/w02-hello2.jpg" width="49%" alt="hello2 연습문제"></p>

- [x] 프로젝트 생성 (Spring Initializr), index.html / hello 페이지, URL 매핑
- [x] 연습문제 : URL 맵핑과 컨트롤러 추가하기 — `/hello2` 에 값 5개 출력

**배운 내용**
- `@Controller` + `@GetMapping` 이 URL 과 메서드를 연결하고, 메서드가 돌려주는 문자열이 `templates/` 의 화면 이름이 된다.
- `Model.addAttribute()` 로 넣은 값을 화면에서 `th:text="${이름}"` 으로 꺼낸다.
- 코드를 GitHub 에 올리고 README 로 진행 상황을 기록하는 흐름 (add → commit → push).

**어려웠던 점**
- 프로젝트를 OneDrive · 한글이 섞인 경로에 만들면 빌드가 이상하게 실패했다.
- 컴퓨터에 Java 17 과 25 가 같이 있어서 터미널마다 다른 버전으로 실행됐다.

**해결 방법**
- 교안대로 프로젝트를 `C:\SPRING_BOOT_학번` 처럼 영어 · 짧은 경로로 옮겼다.
- `JAVA_HOME` 을 JDK 25 로 지정하고 `java -version` 으로 먼저 확인하는 습관을 들였다.

**앞으로 해 볼 것** : 컨트롤러를 기능별로 나누고, 주소 규칙을 미리 정해 두기.

**소스** : [DemoController.java](src/main/java/com/example/demo/controller/DemoController.java) · [hello.html](src/main/resources/templates/hello.html) · [hello2.html](src/main/resources/templates/hello2.html)

---

## 3주차 · 포트폴리오 작성하기 (프론트)
<p><img src="docs/images/w03-main.jpg" width="49%" alt="메인 화면"> <img src="docs/images/w03-detail.jpg" width="49%" alt="웹 개발 상세"></p>

- [x] TemplateMo 578 First Portfolio (Bootstrap 5) 적용 → 이후 피그마 '컬러 시안 v1' 로 다시 디자인
- [x] 정적 자원 경로를 Thymeleaf `@{...}` 로 변환, 내 정보로 내용 수정, 서비스 4개 · 웹 개발 상세 페이지
- [x] 연습문제 : 포트폴리오 수정하기 — 나머지 서비스(AI · 디자인 · 앱) 상세 페이지 + 아이콘 수정 + Lighthouse 성능 분석
  - `detailed_web.html` 을 재활용해 [detailed_ai.html](src/main/resources/templates/detailed_ai.html) · [detailed_design.html](src/main/resources/templates/detailed_design.html) 추가 (같은 구조 · CSS, 내용만 교체), 메인 카드 '상세 준비 중' → Discover More 링크
  - 아이콘 : 웹 `bi-globe` → `bi-code-slash`, AI `bi-robot` → `bi-stars`, 디자인 · 앱 `bi-palette` → `bi-phone`

<p><img src="docs/images/ex03-ai.jpg" width="49%" alt="AI 활용 상세"> <img src="docs/images/ex03-design.jpg" width="49%" alt="디자인 앱 상세"></p>

**Lighthouse 성능 분석 (메인 화면, Edge 헤드리스 · Lighthouse 12)**

| 측정 | 모바일 | PC |
|---|---|---|
| Performance 점수 | **68** | **96** |
| FCP (첫 화면이 그려지는 시간) | 3.3 s | 0.7 s |
| LCP (가장 큰 요소가 보이는 시간) | 7.5 s | 1.1 s |
| 개선 후 (텍스트 압축 켬) | **71** · LCP 6.4 s | **98** · LCP 0.7 s |

- **왜 차이가 날까?** 모바일 검사는 느린 4G 네트워크와 CPU 4배 느리게를 흉내 낸다. 같은 파일이라도 내려받고 해석하는 시간이 몇 배로 늘어서 점수가 떨어진다.
- **성능을 가장 떨어뜨리는 항목 2개**
  1. **렌더링 차단 리소스** (모바일 약 2.0초) : `<head>` 의 CSS · 웹 폰트를 다 받을 때까지 화면을 그리지 못한다.
  2. **사용하지 않는 CSS** (약 349 KiB · 1.9초) : Bootstrap · 템플릿 CSS 를 통째로 받지만 실제로 쓰는 규칙은 일부.
- 3위였던 **텍스트 압축 없음**(380 KiB · 1.6초)은 `application.properties` 의 `server.compression.enabled=true` 한 줄로 해결했다 → 위 표의 '개선 후'.

**배운 내용**
- `static/` 은 그대로 내려가는 파일(CSS · JS · 이미지), `templates/` 는 서버가 값을 채워서 만드는 화면.
- `th:href="@{/css/...}"` 를 쓰면 앱 주소가 바뀌어도 경로가 깨지지 않는다.

**어려웠던 점**
- 템플릿을 옮기자 CSS · 이미지가 하나도 안 나왔다 (상대 경로 `css/...` 가 페이지 주소에 따라 달라짐).
- 템플릿 CSS 가 모든 체크박스를 큰 타일 모양으로 바꿔서, 나중에 만든 로그인 화면 체크박스까지 깨졌다.

**해결 방법**
- 모든 정적 자원 경로를 `@{/...}` 절대 경로로 바꾸고, 개발자 도구 Network 탭에서 404 난 파일부터 하나씩 확인했다.
- 해당 화면에만 범위를 좁힌 CSS 로 덮어썼고, 최종적으로는 피그마 디자인에 맞춘 내 CSS(`nayeon-v1.css`)로 교체했다.

**앞으로 해 볼 것** : 상세 페이지 3개를 템플릿 하나 + 서비스별 데이터로 합치기, 안 쓰는 CSS 를 덜어내 모바일 점수 올리기.

**소스** : [index.html](src/main/resources/templates/index.html) · [detailed_web.html](src/main/resources/templates/detailed_web.html) · [nayeon-v1.css](src/main/resources/static/css/nayeon-v1.css)

---

## 4주차 · 데이터베이스 연동 및 테스트
<img src="docs/images/w04-testdb.jpg" width="49%" alt="testdb 회원 목록">

- [x] MySQL 연결 (HikariPool Start completed), DB 계정 정보 분리
- [x] MVC 폴더 구조 (controller · model/domain · repository · service), `TestDB` 엔티티 · 리포지토리 · 서비스, `/testdb` 목록 (`th:each`)
- [x] 연습문제 : 사용자 정보 수정 및 출력하기 — [TestDB.java](src/main/java/com/example/demo/model/domain/TestDB.java) 에 `age`(Integer) · `gender` 추가, INSERT 로 값 넣고 [testdb.html](src/main/resources/templates/testdb.html) 에 나이 · 성별 칸 출력
  - `int` 대신 `Integer` : 나이를 모르는 행은 null 로 둘 수 있어야 해서

**배운 내용**
- `@Entity` 클래스 하나가 테이블 하나가 되고, `JpaRepository` 를 상속하기만 해도 `findAll()` · `save()` 가 생긴다.
- 컨트롤러 → 서비스 → 리포지토리로 역할을 나누는 이유 (화면 / 규칙 / DB 를 따로 바꿀 수 있게).

**어려웠던 점**
- 저장소가 공개라서 `application.properties` 에 DB 비밀번호를 그대로 쓰면 GitHub 에 노출된다.
- MySQL root 비밀번호를 잊어버려 서버가 `Access denied` 로 시작되지 않았다.

**해결 방법**
- 비밀번호만 `application-secret.properties` 로 빼고 `.gitignore` 에 등록, `spring.config.import` 로 불러왔다. 커밋 전에 `git diff --cached` 로 비밀번호가 없는지 확인한다.
- 관리자 PowerShell 에서 `mysqld --init-file` 로 root 비밀번호를 재설정했다. (메모장이 파일을 바탕화면에 저장해서 `C:\` 로 복사해야 했음 · 재설정 후 그 파일은 바로 삭제)

**앞으로 해 볼 것** : 테이블 변경 이력을 남기는 방법(Flyway 등) 알아보기.

**소스** : [TestDB.java](src/main/java/com/example/demo/model/domain/TestDB.java) · [TestService.java](src/main/java/com/example/demo/model/service/TestService.java) · [testdb.html](src/main/resources/templates/testdb.html) · [application.properties](src/main/resources/application.properties)

---

## 5주차 · 로그인 / 로그아웃 및 암호화
<p><img src="docs/images/w05-login.jpg" width="49%" alt="로그인"> <img src="docs/images/w05-signup.jpg" width="49%" alt="회원가입"></p>

- [x] Spring Security 로그인 / 로그아웃, 회원가입, 비밀번호 BCrypt 암호화, 메뉴 로그인 상태 표시 (`sec:authorize`)
- [x] 연습문제 : 로그인 상태 유지 · 비밀번호 확인
  - ① [SecurityConfig.java](src/main/java/com/example/demo/config/SecurityConfig.java) `.rememberMe(key, 7일)` → 체크하고 로그인하면 `remember-me` 쿠키 발급, **세션 쿠키 없이 그 쿠키만으로 /mypage 200** 확인
  - ② [MemberService.signup()](src/main/java/com/example/demo/model/service/MemberService.java) : 저장 **전에** password ≠ passwordConfirm 이면 "비밀번호가 일치하지 않습니다." → 가입 화면에 표시, DB 에 행이 생기지 않음 확인

**배운 내용**
- 비밀번호는 되돌릴 수 없는 해시(BCrypt)로만 저장하고, 로그인할 때 해시끼리 비교한다.
- 상태를 바꾸는 POST 요청에는 CSRF 토큰이 필요하다 (`th:action` 을 쓰면 자동으로 들어감).

**어려웠던 점**
- 화면에 권한을 출력하니 `ROLE_USER` 말고 `FACTOR_PASSWORD` 라는 모르는 값이 같이 나왔다.
- Git Bash 의 curl 로 회원가입을 테스트하면 한글 이름이 깨져서 400 이 났다.

**해결 방법**
- Spring Security 7 이 "어떤 방법으로 인증했는지"를 권한 목록에 함께 넣는다는 걸 알게 되어, 화면에서는 `ROLE_` 로 시작하는 것만 걸러서 보여 줬다.
- 콘솔 인코딩 문제라서 테스트는 영어 값으로 하고, 한글은 브라우저에서 확인했다.

**앞으로 해 볼 것** : 로그인 실패 횟수 제한, remember-me 토큰을 DB 에 저장하는 방식(PersistentTokenRepository) 비교.

**소스** : [SecurityConfig.java](src/main/java/com/example/demo/config/SecurityConfig.java) · [MemberService.java](src/main/java/com/example/demo/model/service/MemberService.java) · [login.html](src/main/resources/templates/login.html) · [signup.html](src/main/resources/templates/signup.html)

---

## 6주차 · 권한 관리 및 관리자 페이지
<p><img src="docs/images/w06-mypage.jpg" width="49%" alt="내 정보"> <img src="docs/images/w06-admin-members.jpg" width="49%" alt="관리자 회원 관리"></p>
<img src="docs/images/w06-403.jpg" width="49%" alt="403 접근 거부">

- [x] 접근 제어 3단계 : 화면 `sec:authorize` · URL `hasRole` · 메서드 `@PreAuthorize`
- [x] 내 정보 `/mypage`, 관리자 회원 관리 `/admin/members`, 403 화면 (student2 로 관리자 주소 입력)
- [x] 연습문제 : 관리자 보호 & 매니저(MANAGER) 권한 추가하기
  - ① `checkNotMe()` : 대상이 `SecurityContextHolder … getName()` 과 같으면 거부 → 화면 "자기 자신의 권한 변경·삭제는 할 수 없습니다.", API 400
  - ② 화이트리스트에 `MANAGER` 추가, `/testdb` 는 `hasAnyRole("ADMIN", "MANAGER")` → MANAGER 200 · USER 403
  - 추가 도전 : 메뉴의 '회원목록' 을 `sec:authorize="hasAnyRole('ADMIN', 'MANAGER')"` 로 USER 에게 숨김, MANAGER 배지 추가

**배운 내용**
- 버튼을 숨기는 것(화면)은 편의일 뿐, 진짜 막는 건 URL · 메서드 단계라는 것. 세 단계를 겹쳐 두어야 안전하다.

**어려웠던 점**
- DB 에서 권한을 ADMIN 으로 바꿨는데도 관리자 메뉴가 안 보였다.

**해결 방법**
- 권한은 **로그인하는 순간 세션에 복사**된다. 다시 로그인해야 반영된다는 걸 확인하고, 내 정보 화면에 "DB 권한"과 "세션 권한"을 나란히 보여 주도록 만들었다.

**앞으로 해 볼 것** : "마지막 관리자" 는 다른 관리자도 못 내리게 막기 (관리자 수 세기), 역할 계층(ADMIN > MANAGER > USER).

**소스** : [AdminController.java](src/main/java/com/example/demo/controller/AdminController.java) · [mypage.html](src/main/resources/templates/mypage.html) · [admin/members.html](src/main/resources/templates/admin/members.html) · [error/403.html](src/main/resources/templates/error/403.html)

---

## 7주차 · REST API와 JSON
<img src="docs/images/w07-members-api.jpg" width="100%" alt="회원 관리 API 버전 - 오른쪽 요청 기록">

> 오른쪽 "요청 기록" : 목록 GET 200 · 없는 회원 GET 404 · 빈 값 POST 400 을 화면 새로고침 없이 fetch 로 보낸 결과

- [x] `@RestController`, 응답 DTO(record), Basic 인증, 상태 코드(200 · 201 · 204 · 400 · 401 · 403 · 404), fetch 화면 `/admin/members-api`
- [x] 연습문제 : 회원 검색 API & 오류 처리 한 곳에 모으기
  - ① `GET /api/admin/members?keyword=student` → `findByUsernameContainingOrNameContainingOrderById` (검색어 없으면 전체), 관리 화면에 검색창 추가
  - ② [AdminApiController](src/main/java/com/example/demo/controller/AdminApiController.java) 의 try-catch 3개를 지우고 [ApiExceptionHandler](src/main/java/com/example/demo/controller/ApiExceptionHandler.java) 의 `@ExceptionHandler(IllegalArgumentException)` → 400 으로 모음. 지운 뒤에도 빈 값 · SUPER · 본인 변경이 **같은 400 {"error"}**

<img src="docs/images/ex07-search.jpg" width="100%" alt="회원 검색 API">

**배운 내용**
- 화면 대신 JSON 을 돌려주고, 결과는 **상태 코드**로 알려 준다 (만들기 201 + `Location`, 삭제 204, 없음 404).
- 엔티티를 그대로 돌려주지 않고 DTO 로 필요한 값만 보낸다.

**어려웠던 점**
- 로그인 안 한 상태로 API 를 부르면 401 대신 **로그인 화면 HTML** 이 200 으로 돌아왔다.
- 엔티티를 그대로 JSON 으로 내보내니 비밀번호 해시까지 응답에 들어갔다.
- 회원 등록 JSON 에 `"role":"ADMIN"` 을 몰래 넣으면 관리자가 될 수 있는지 걱정됐다.

**해결 방법**
- API 주소(`/api/**`)에는 로그인 화면으로 보내는 대신 401 을 돌려주는 진입점을 따로 지정하고, CSRF 검사는 API 만 제외했다.
- `MemberResponse` record 로 아이디 · 이름 · 권한만 내보냈다.
- 등록 요청 DTO 에 role 필드 자체를 두지 않아서 무시되게 했다 (테스트 결과 USER).

**앞으로 해 볼 것** : 오류 응답에 코드 · 시간을 더해 모양을 표준화(ProblemDetail), 검색 결과도 페이징.

**소스** : [AdminApiController.java](src/main/java/com/example/demo/controller/AdminApiController.java) · [MemberResponse.java](src/main/java/com/example/demo/model/dto/MemberResponse.java) · [members-api.html](src/main/resources/templates/admin/members-api.html)

### 7주차 API 테스트 결과 (Postman / curl, Basic 인증)
| 요청 | 계정 | 결과 |
|---|---|---|
| `GET /api/hello` | 없음 | 200 `{"message":"안녕하세요, REST API!", ...}` |
| `GET /api/me` | 없음 / student2 / 틀린 비밀번호 | 401 / 200 (password 없음) / 401 |
| `GET /api/admin/members` | student2 / admin | 403 / 200 |
| `GET /api/admin/members/9999` | admin | 404 |
| `POST /api/admin/members` (JSON) | admin | 201 + `Location`, 같은 아이디 400, 빈 값 400, 폼 전송 415, `"role":"ADMIN"` 몰래 넣어도 USER |
| `PATCH /api/admin/members/{id}/role` | admin | `{"role":"ADMIN"}` 200, `{"role":"SUPER"}` 400, PUT 405 |
| `DELETE /api/admin/members/{id}` | student2 / admin | 403 / 204 → 다시 조회 404 |

---

## 9주차 · 게시판 CRUD와 본인 확인
<p><img src="docs/images/w09-write.jpg" width="49%" alt="글쓰기"> <img src="docs/images/w09-404.jpg" width="49%" alt="없는 글 404"></p>

- [x] `Post` (@ManyToOne 작성자), 글쓰기 · 목록 · 상세 · 수정 · 삭제, 본인 확인 (남의 글 수정 · 삭제 403, 관리자 삭제), 없는 글 404
- [x] 연습문제 : 조회수 & 내가 쓴 글 모아 보기
  - ① `PostService.read(id)` (`@Transactional`, save() 없이 변경 감지) → 같은 글 3번 열기 : 조회 1 → 4
  - ② `GET /board/my` : `findByAuthor_Username` (메서드 이름만 추가), 목록 화면 재사용 + `listTitle` "내가 쓴 글", 비로그인 → 로그인 화면

<img src="docs/images/ex09-my.jpg" width="100%" alt="내가 쓴 글">

**배운 내용**
- 글과 작성자를 `@ManyToOne` 으로 연결하면 글을 쓴 사람이 누구인지 DB 가 기억한다.
- "본인 글인지"는 화면이 아니라 서비스에서 다시 확인해야 한다.
- 글은 DB 에 저장되고 깃에는 코드만 올라간다 (테스트 글은 GitHub 에 없다).

**어려웠던 점**
- 수정 버튼을 숨겼는데도, 주소창에 `/board/1/edit` 을 직접 치거나 POST 를 보내면 남의 글이 바뀔 수 있었다.

**해결 방법**
- 서비스에서 로그인한 사람과 작성자를 비교해 다르면 403 을 던지게 했고, student3 계정으로 남의 글 수정 · 삭제 주소를 직접 보내 403 이 나오는지 확인했다.

**앞으로 해 볼 것** : 새로고침할 때마다 조회수가 오르지 않게 (세션 · 쿠키로 하루 1번).

**소스** : [BoardController.java](src/main/java/com/example/demo/controller/BoardController.java) · [PostService.java](src/main/java/com/example/demo/model/service/PostService.java) · [Post.java](src/main/java/com/example/demo/model/domain/Post.java) · [board/form.html](src/main/resources/templates/board/form.html)

### 9주차 게시판 테스트 결과
| 계정 | 하는 일 | 결과 |
|---|---|---|
| 비로그인 | 목록 / 상세 / `/board/write` | 200 (글쓰기·수정 버튼 없음) / 200 / 로그인 화면 |
| student2 | 글쓰기, 빈 제목, 내 글 수정 | 상세로 이동 / "제목과 내용을 모두 입력하세요." / "수정" 시간 표시 |
| student3 | 남의 글 `/board/1/edit` 주소 입력, POST 수정·삭제 | 403 · 403 · 403 (제목 그대로) |
| admin | 남의 글 보기 / 수정 / 삭제 | "관리자 삭제" 버튼 / 403 (수정은 본인만) / 삭제 → 404 |

---

## 10주차 · 페이징 검색과 댓글
<p><img src="docs/images/w10-search.jpg" width="49%" alt="검색 결과"> <img src="docs/images/w10-comments.jpg" width="49%" alt="댓글"></p>

- [x] 페이징 (`Pageable` · `Page`, 10개씩), 검색 (JPQL `@Query` + 파라미터 바인딩), 댓글 (`Comment` 글 · 작성자 N:1, 쓰기 · 삭제, PRG)
- [x] 삭제 정리 : 글 → 댓글 cascade, 글 · 댓글 있는 회원 삭제 막기
- [x] 연습문제 : 내가 쓴 글 페이징 · 작성자로 검색
  - ① `findByAuthor_Username(username, Pageable)` → 10개씩, `pageUrl` 을 넘겨 페이지 링크가 `/board/my?page=1`
  - ② 검색 범위 선택(제목+내용 / 작성자) : JPQL `p.author.name LIKE %:name%` (posts JOIN member 자동), 2페이지 링크에도 `type=writer` 유지

<img src="docs/images/ex10-writer.jpg" width="100%" alt="작성자로 검색">

**배운 내용**
- `Pageable` 을 넘기면 JPA 가 `limit` 쿼리와 전체 개수 쿼리를 알아서 만든다.
- 저장한 뒤 바로 화면을 그리지 않고 다른 주소로 보내면(PRG), 새로고침해도 댓글이 두 번 등록되지 않는다.
- DB 가 거부하기 전에 서비스가 먼저 검사해야 사용자에게 친절한 안내를 줄 수 있다.

**어려웠던 점**
- 검색창에 `' OR 1=1 --` 같은 값을 넣으면 SQL 이 조작될까 걱정됐다.
- 댓글이 달린 글을 지우자 외래 키 오류로 500 이 났고, 글을 쓴 회원을 지울 때도 마찬가지였다.

**해결 방법**
- 검색어를 문자열로 이어 붙이지 않고 `:keyword` 파라미터 바인딩으로 넘겨서, 그 값이 그냥 "글자"로만 취급되게 했다 (결과 0건).
- 글 → 댓글은 `cascade` 로 함께 지우고, 회원은 글 · 댓글이 있으면 삭제 전에 막고 안내 메시지를 보여 주게 했다. SQL 로그에서 `delete from comments` → `delete from posts` 순서를 확인했다.

**앞으로 해 볼 것** : 페이지 번호가 많을 때 앞뒤 몇 개만 보여 주기, 검색 조건이 늘면 Specification / QueryDSL 로 조합하기.

**소스** : [PostRepository.java](src/main/java/com/example/demo/model/repository/PostRepository.java) · [CommentService.java](src/main/java/com/example/demo/model/service/CommentService.java) · [board/list.html](src/main/resources/templates/board/list.html) · [board/detail.html](src/main/resources/templates/board/detail.html)

### 10주차 테스트 결과 (테스트 글 105개)
| 구분 | 하는 일 | 결과 |
|---|---|---|
| 페이징 | `/board` · `?page=1` · 마지막 · `?page=-1` · `?page=999` | 10개 "1 / 11 페이지" · 다음 10개 · 남은 6개 · 첫 페이지 · 빈 목록 (오류 없음) |
| SQL | 목록 1페이지 | `... order by id desc limit ?,?` + `select count(...)` 2번 |
| 검색 | "스터디" · 2페이지 · "파이썬" · 공백 · `' OR 1=1 --` | 13개 2페이지 · keyword 유지 · "검색 결과가 없습니다." · 전체 · 0개 (바인딩) |
| 댓글 | 비로그인 · 쓰기 · 빈 댓글 · F5 | "로그인하면 댓글을 쓸 수 있습니다." · 오래된 순 · "1~500자" 안내 · 중복 등록 없음 (PRG) |
| 댓글 삭제 | 글 주인이 남의 댓글 · 본인 · 관리자 | 403 · 삭제 · 모든 댓글에 "관리자 삭제" |
| 삭제 정리 | 댓글 달린 글 삭제 · 댓글 쓴 회원 삭제 | `delete from comments` → `delete from posts` · 500 대신 안내 메시지 (API 400) |

---

## 11주차 · 파일 업로드 / 신청 바구니와 트랜잭션
<p><img src="docs/images/w11-recruit.jpg" width="49%" alt="모집글 상세"> <img src="docs/images/w11-cart.jpg" width="49%" alt="신청 바구니"></p>

- [x] 모집글 (정원 · 신청 인원 · 남은 자리), 포스터 업로드 (FileStore 보안 4원칙, 5MB 제한, 413), 신청 바구니 (세션), 신청 확정 (`Enrollment`, `@Transactional` 롤백)
- [x] 연습문제 : 신청 취소 & 신청자가 있는 모집글 삭제 정리
  - ① `POST /cart/enrollments/{id}/cancel` : 본인 신청만 (남의 번호 403), 신청 내역 삭제 + 인원 - 1 을 한 트랜잭션으로, save() 없이 변경 감지 — 13주차 이후라 취소도 `findByIdForUpdate` 로 같은 잠금을 잡는다
  - ② 신청자가 있는 모집글 삭제 → `?deleteError` 안내, 신청 내역이 있는 회원 삭제 → 400 "신청 내역이 있는 회원은 삭제할 수 없습니다.", 신청자 없는 포스터 글 삭제 → `uploads/` 의 파일도 삭제 확인

<img src="docs/images/ex11-cancel.jpg" width="100%" alt="신청 취소 버튼">

**배운 내용**
- 바구니처럼 잠깐만 필요한 값은 DB 가 아니라 **세션**에 둔다 (사람마다 따로, 로그아웃하면 사라짐).
- `@Transactional` 안에서 하나라도 실패하면 앞에서 한 일까지 모두 되돌린다.

**어려웠던 점**
- 업로드는 위험한 기능이라 무엇을 막아야 하는지 감이 안 왔다 (확장자만 바꾼 가짜 이미지, 같은 이름 덮어쓰기, `../` 경로).
- 바구니의 B · C 를 함께 확정하는데 C 가 마감이면, B 만 신청된 채로 남는 문제가 있었다.

**해결 방법**
- 저장 이름은 UUID 로 새로 만들고, 확장자가 아니라 **파일 내용**으로 이미지인지 확인하고, 저장 폴더 밖으로 못 나가게 경로를 검사하고, 크기는 5MB 로 제한했다 (넘으면 413 안내 화면).
- 확정을 한 메서드 · 한 트랜잭션으로 묶어서 C 에서 실패하면 B 도 0/5 로 되돌아가는 것을 직접 확인했다.

**앞으로 해 볼 것** : 모집글을 지우는 대신 '모집 종료' 상태로 바꾸기(소프트 삭제), 취소 기한 정하기.

**소스** : [FileStore.java](src/main/java/com/example/demo/model/service/FileStore.java) · [EnrollmentService.java](src/main/java/com/example/demo/model/service/EnrollmentService.java) · [CartController.java](src/main/java/com/example/demo/controller/CartController.java) · [cart.html](src/main/resources/templates/cart.html) · [error/413.html](src/main/resources/templates/error/413.html)

### 11주차 테스트 결과
| 구분 | 하는 일 | 결과 |
|---|---|---|
| 모집글 | 모집 인원 5 / 비움 / 0 · 101 | 정원 5 · 신청 0 · 남은 5, 목록 "모집 0/5" / 일반 글 / "모집 인원은 1~100명으로 입력하세요." |
| 포스터 | PNG / 로그아웃 후 보기 / 가짜이미지.png / 3MB / 7MB | `uploads/`에 UUID 이름 / 200 / "이미지 파일이 아닙니다." / 저장 / 413 "파일이 너무 큽니다" |
| 바구니 | 담기 · 같은 글 두 번 · 다른 사람 · 비로그인 | 배지 숫자 (중복 없음) · 빈 바구니 (세션이 다름) · 로그인 화면 |
| 신청 확정 | A 확정 → A 다시 | "1개 … 확정" A 1/5 → "이미 신청한 모집글입니다" |
| 트랜잭션 | B · C 확정 중 C 마감 (student3 이 먼저) | "정원이 마감되었습니다 : C", **B 0/5 (롤백)** → C 빼고 다시 확정 → B 1/5 |

---

## 12주차 · WebSocket 실시간 알림
<img src="docs/images/w12-realtime.jpg" width="100%" alt="admin 화면 - student2 가 신청하자 새로고침 없이 남은 자리와 알림이 바뀜">

> admin 이 모집글 상세를 열어 둔 상태에서 student2 가 신청 확정 → 새로고침 없이 신청 1 · 남은 자리 4 · 20% 로 바뀌고 오른쪽 아래에 알림이 뜬다.

- [x] `/ws` 연결 (같은 사이트만), 남은 자리 `/topic/seats` (모두에게), 개인 알림 `/user/queue/notifications` (모집글 쓴 사람에게만)
- [x] `@TransactionalEventListener` 로 **커밋 뒤에만** 전송 (롤백되면 유령 메시지 없음)
- [x] 연습문제 : 신청 취소도 실시간 & 댓글 알림
  - ① `cancel()` 끝에 이벤트 두 줄 → 열어 둔 상세의 남은 자리가 늘고, 글쓴이에게 "Kim님이 '…' 신청을 취소했습니다. (1/5)"
  - ② `CommentService.write()` 에 `@Transactional` + 알림 이벤트 → "Kim님이 '…' 에 댓글을 남겼습니다." (내 글에 내 댓글은 생략). `@Transactional` 이 없으면 커밋이 없어서 `@TransactionalEventListener` 가 실행되지 않는 함정
  - 확인 : admin 으로 상세 화면을 열어 둔 채 student2 가 취소 · 댓글 → 두 알림이 새로고침 없이 도착

**배운 내용**
- HTTP 는 브라우저가 물어봐야 답하지만, WebSocket 은 연결을 열어 두고 서버가 먼저 보낼 수 있다.
- STOMP 의 주소 규칙 : `/topic/...` 은 구독한 모두에게, `/user/queue/...` 는 특정 사용자에게만.

**어려웠던 점**
- 강의에서 쓰는 `stomp.umd.min.js` 파일이 내 프로젝트에 없었다.
- 11주차의 롤백 상황(C 마감)에서도 B 의 "남은 자리 4" 메시지가 먼저 나가 버리면, 실제로는 신청이 안 됐는데 화면만 바뀌는 문제가 생길 수 있었다.

**해결 방법**
- STOMP 1.2 의 연결 순서(CONNECT → CONNECTED → SUBSCRIBE → MESSAGE)를 보고 `realtime.js` 에 직접 구현했다. 연결 상태 배지와 끊김 안내도 넣었다.
- 메시지를 바로 보내지 않고 이벤트로 남겨 두었다가, 트랜잭션이 **커밋된 뒤에만** 보내도록 `@TransactionalEventListener` 를 썼다. 세 연결(비로그인 · admin · student3)로 동시에 테스트해 롤백 때는 메시지가 하나도 없는 것을 확인했다.

**앞으로 해 볼 것** : 알림을 DB 에 저장해서 접속하지 않은 동안 온 알림도 보여 주기.

**소스** : [WebSocketConfig.java](src/main/java/com/example/demo/config/WebSocketConfig.java) · [RealtimeNotifier.java](src/main/java/com/example/demo/model/service/RealtimeNotifier.java) · [realtime.js](src/main/resources/static/js/realtime.js) · [fragments/realtime.html](src/main/resources/templates/fragments/realtime.html)

### 12주차 실시간 테스트 결과 (비로그인 · admin · student3 세 연결로 동시에 확인)
| # | 하는 일 | 결과 |
|---|---|---|
| 연결 | `/ws` Origin 우리 사이트 / 다른 사이트 | 101 Switching Protocols / 403 |
| 1 | student2 가 admin 의 모집글 A 확정 | 세 연결 모두 남은 자리 4 · admin 에게만 "Kim님이 '…A' 에 신청했습니다. (1/5)" |
| 2 | B · C 확정 중 C 마감 (롤백) | 화면 "정원이 마감되었습니다 : C" · **메시지 · 알림 모두 없음** (B 남은 자리 5 그대로) |
| 3 | C 빼고 B 다시 확정 | 남은 자리 4 · admin 알림 |
| 4 | admin 이 자기 글에 신청 | 남은 자리만, 본인 알림 없음 |
| 화면 | 상세를 열어 둔 채 다른 사람이 신청 | 새로고침 없이 신청 3 · 남은 자리 2 · 60%, 숫자가 노랗게 반짝 |

---

## 13주차 · 동시성 제어와 선착순 신청
<img src="docs/images/w13-rush.jpg" width="100%" alt="동시 신청 실험 화면 - 정원 5 에 30명 동시, 성공 5 거절 25 서버 오류 0">

> 정원 5 인 모집글 E 에 서로 다른 회원 30명이 같은 순간 신청 → 잠금 + UNIQUE 를 넣은 뒤에는 **성공 5 · 거절 25 · 서버 오류 0**

- [x] 단계 1 : 신청 API `POST /api/enrollments?postIds=` (Basic 인증), 정원 마감 · 이미 신청 · 일반 글 → **409 Conflict**
- [x] 단계 2 : 동시 신청 실험 화면 `/rush.html` 로 30명 동시 신청 → 문제 4가지 재현
- [x] 단계 3 : 비관적 잠금 `@Lock(PESSIMISTIC_WRITE)` → `SELECT ... FOR UPDATE` (정원 · 숫자 · 500 해결)
- [x] 단계 4 : `@UniqueConstraint(member_id, post_id)` + `DataIntegrityViolationException` → 409 (중복 해결)
- [x] 연습문제 : 잠그는 순서 & 동시 요청 — `confirm()` 에서 `new TreeSet<>(postIds)` 로 **모두 번호 순으로 잠금** → F,G / G,F 섞어서 30명 : 500 13 ~ 15개 → **0개**, SQL ③ F · G 신청인원 30 = 실제 30

**배운 내용**
- 신청 코드는 **읽기 → 검사 → 저장**인데, 두 요청이 동시에 읽으면 둘 다 "남은 자리 1"을 보고 통과한다 (경쟁 상태).
- 비관적 잠금은 읽을 때 행을 잠가서 뒤에 온 요청을 줄 세운다. 대가는 기다림이라 잠근 동안의 일은 짧게 (메일 · 파일은 12주차처럼 커밋 뒤에).
- MySQL 기본(REPEATABLE READ)에서 보통 SELECT 는 "처음 찍은 사진"을 본다. 잠근 행(모집글)만 최신이라, 다른 표(신청 내역) 검사는 UNIQUE 제약으로 막아야 한다.
- 정원은 잠금이, 중복은 UNIQUE 가 지킨다. 코드 검사(`existsBy`)는 친절한 안내, DB 제약은 마지막 방어선.

**어려웠던 점**
- 혼자 눌러 볼 때는 아무 문제가 없었는데, 30명이 동시에 누르니까 정원이 넘치고 서버 오류까지 나는 걸 보고 동시성 버그가 진짜 무섭다고 느꼈다. 테스트할 때 안 보이면 모르고 넘어갈 수도 있다는 게 제일 무서웠다.
- 교안의 제공 코드(`rush.html` · `rush.js` · 테스트 SQL)가 내 컴퓨터에 없었다.
- 잠금을 넣었는데도 user01 이 5번 동시에 누르면 **5번 모두 성공**했다. 줄을 섰는데 왜 앞사람의 신청이 안 보이는지 이해하기 어려웠다.
- UNIQUE 를 넣고 다시 시작했는데, 실험에서 생긴 중복 줄이 남아 있으면 제약이 **오류 없이 조용히** 안 만들어진다.

**해결 방법**
- 교안의 화면 설명(모집글 번호 · 누가 · 요청 수 · 결과)대로 [rush.html](src/main/resources/static/rush.html) · [rush.js](src/main/resources/static/js/rush.js) 를 직접 만들고, 테스트 SQL 도 ① ~ ⑤ 순서 그대로 [docs/sql/13주차_동시성테스트.sql](docs/sql/13%EC%A3%BC%EC%B0%A8_%EB%8F%99%EC%8B%9C%EC%84%B1%ED%85%8C%EC%8A%A4%ED%8A%B8.sql) 로 작성했다. (테스트 회원 비밀번호는 새로 만든 BCrypt 해시)
- 스냅숏 읽기 때문이라는 걸 알고 UNIQUE 제약을 추가했다. 위반 예외를 `IllegalStateException` 으로 바꿔 던져서 API 는 409, 바구니 화면은 빨간 안내가 되게 했다.
- 재시작 전에 SQL ④ 로 초기화하고, 전체 표에도 중복이 없는지 먼저 확인한 뒤 SQL ⑤ 로 제약이 생겼는지 확인했다 (`alter table enrollments add constraint ... unique (member_id, post_id)`).

**앞으로 해 볼 것** : 서버가 여러 대일 때를 위한 조건부 UPDATE · 분산 잠금 비교.

**소스** : [EnrollmentApiController.java](src/main/java/com/example/demo/controller/EnrollmentApiController.java) · [ApiExceptionHandler.java](src/main/java/com/example/demo/controller/ApiExceptionHandler.java) · [PostRepository.java](src/main/java/com/example/demo/model/repository/PostRepository.java) · [EnrollmentService.java](src/main/java/com/example/demo/model/service/EnrollmentService.java) · [Enrollment.java](src/main/java/com/example/demo/model/domain/Enrollment.java)

### 13주차 테스트 결과 (모집글 D 정원 1 · E 정원 5, 실험마다 SQL ④ 초기화)
| 단계 | 실험 | 성공 | 409 | 500 | DB 신청인원 · 실제 · 중복 |
|---|---|---|---|---|---|
| 1 | Postman 한 번씩 : E · 같은 요청 · D · D(user02) · 일반 글 · 인증 없음 | 200 · — | 이미 신청 · 정원 마감 · 모집글 아님 | — | 401 (인증 없음) |
| 2 잠금 없음 | D 에 30명 | 3 | 26 ~ 27 | 0 ~ 1 | 1 · **3** · 0 (정원 1 에 3명) |
| 2 잠금 없음 | E 에 30명 | 8 ~ 9 | 15 | 6 ~ 7 | 5 · **8 ~ 9** · 0 (숫자 불일치, 로그 `Deadlock found`) |
| 2 잠금 없음 | E 에 user01 혼자 5번 | 2 | 0 | 3 | 1 · 2 · **1** (중복) |
| 3 FOR UPDATE | D 에 30명 / E 에 30명 | 1 / 5 | 29 / 25 | **0** | 1 · 1 · 0 / 5 · 5 · 0 |
| 3 FOR UPDATE | E 에 user01 혼자 5번 | **5** | 0 | 0 | 5 · 5 · **4** (스냅숏 읽기 → 아직 중복) |
| 4 + UNIQUE | D 에 30명 / E 에 30명 | 1 / 5 | 29 / 25 | 0 | 1 · 1 · 0 / 5 · 5 · 0 |
| 4 + UNIQUE | E 에 user01 혼자 5번 | **1** | 4 "이미 신청" | 0 | 1 · 1 · **0** |
| 연습 ① 고치기 전 | F,G 함께 30명 (짝수 번째는 G,F) | 15 ~ 17 | 0 | **13 ~ 15** | 교착 상태 |
| 연습 ① TreeSet 후 | 같은 실험 4번 | **30** | 0 | **0** | F · G 30 · 30 · 0 |

---

## 화면 디자인 통일 (피그마 → 코드)
피그마에서 '와이어프레임 초안 v1' · '컬러 시안 v1' 을 먼저 만들고, 그대로 코드에 옮겼습니다. 코드가 바뀌면 피그마도 같이 고칩니다.

- [x] 공통 메뉴 : 피그마 컴포넌트 `Nav/Global` → [fragments/nav.html](src/main/resources/templates/fragments/nav.html) 하나로 모든 화면에서 재사용
- [x] 게시판 목록 · 상세 · 글쓰기 · 신청 바구니 : 포스터 배너 · 모집 카드 · 파스텔 글 카드 — [board-v1.css](src/main/resources/static/css/board-v1.css)
- [x] 로그인 · 회원가입 · 내 정보 · 관리자(기본 / API) · 403 · 404 · 413 · 공통 오류 [error.html](src/main/resources/templates/error.html) — [pages-v1.css](src/main/resources/static/css/pages-v1.css)
- [x] 메인 Contact 실제 이메일 · 프로젝트 썸네일 3장 (복셀 캐릭터 변형)

**PC 1280 · 모바일 390 같이 설계하기**
피그마에서 PC(1280)와 모바일(390) 화면을 같이 그리고, 코드는 미디어 쿼리로 나눴다. 모바일에서는 가로로 여러 개 놓였던 게시판 카드와 모집 카드를 한 줄에 하나씩 보이게 바꾸고, 신청 바구니의 "신청 확정" 상자도 목록 아래로 내렸다. 글쓰기 입력 칸이나 동시 신청 실험 화면의 입력 칸처럼 옆으로 나란히 있던 것도 세로로 쌓았다. 휴대폰에서는 손가락으로 눌러야 하니까 옆으로 빽빽하게 두는 것보다 한 줄씩 크게 보여 주는 게 낫다고 생각했다.

**오류 화면도 같은 디자인으로**
403 · 404 · 413 · 500 같은 오류 화면도 다른 페이지와 같은 스타일로 만들었다. 서버 오류일 때는 "잠시 문제가 생겼어요", 잘못된 요청일 때는 "요청을 처리할 수 없어요"처럼 사용자가 이해할 수 있는 말로 바꾸고, 개발자용 오류 메시지는 화면에 보이지 않게 했다. 그리고 "이전으로" · "메인으로" 버튼을 둬서 오류가 나도 당황하지 않고 바로 돌아갈 수 있게 했다. 오류 화면도 결국 사용자가 보는 화면이라 신경 써야 한다는 걸 이번에 알게 됐다.

**어려웠던 점** : 디자인만 바꾸려다 실시간 표시(`data-seat`)나 처리 중 버튼(`data-busy`) 같은 기능용 속성을 지워 버릴 위험이 있었다.
**해결 방법** : 화면마다 기능용 속성을 먼저 확인해 두고, 디자인을 바꾼 뒤 12주차 실시간 테스트를 다시 돌려 그대로 동작하는지 확인했다.

---

## 문제 해결 기록 (공통)
| 문제 | 원인 | 해결 |
|---|---|---|
| 서버 시작 시 `Access denied for user 'root'` | DB 비밀번호 불일치 | `mysqld --init-file` 로 재설정 → secret 파일 수정 → **다시 빌드** (설정 파일도 jar 안에 들어감) |
| CSS 를 고쳤는데 화면이 그대로 | 실행 중인 jar 는 예전 파일 | 서버 끄고 다시 빌드 · 실행 |
| 서버를 껐는데 8080 이 계속 사용 중 | 백그라운드에서 `spring-boot:run` 이 남긴 java 프로세스 | `java -jar` 로 직접 실행해서 끄면 같이 꺼지게 |
| 클래스가 같은 이름이라 스타일이 섞임 | 여러 화면이 같은 CSS 파일 공유 (`.me`) | 이름을 구체적으로 (`.is-me`) |

## AI 활용 내역
수업 PPT 순서대로 진행하면서 AI(Claude)를 함께 사용했다. 커밋에 붙은 `Co-Authored-By: Claude` 는 AI와 함께 작업한 커밋이라는 표시다.

| 어디에 | AI 도움 | 내가 한 것 |
|---|---|---|
| 오류 해결 | 오류 메시지 · 로그를 보고 원인 후보 설명 | 원인을 이해하고, 고친 뒤 직접 실행해서 확인 |
| 디자인 | 피그마 와이어프레임 · 컬러 시안 조언, 피그마 ↔ 코드 반영 | 디자인 방향 결정, 피그마에서 직접 수정 |
| 코드 작성 | 주차별 실습 · 연습문제 코드 작성 도움 | PPT 기대 결과와 비교하며 테스트, 이해 안 되는 부분은 다시 질문 |
| README 정리 | 작업 기록을 바탕으로 주차별 내용 정리 | 내용 확인, 느낀 점은 내 경험과 생각으로 작성 |

## 느낀 점
자바웹 1을 들어서 자바는 어느 정도 써 봤다고 생각했는데, 스프링 부트로 서버랑 DB까지 연결하는 건 처음이라 생각보다 많이 어려웠다.

솔직히 제일 짜증났던 건 SQL 연동이었다. 코드는 맞게 쓴 것 같은데 서버가 안 켜지고 `Access denied` 오류만 계속 떠서 한참 헤맸다. 혼자서는 뭐가 문제인지 감도 안 와서 AI한테 물어보면서 설정 파일, DB 계정, 빌드가 어떻게 이어지는지 하나씩 이해했고 결국 연동에 성공했다. 이때 오류 메시지를 그냥 넘기지 말고 제대로 읽어야 한다는 걸 느꼈다.

제일 뿌듯했던 건 오류를 하나씩 잡아서 화면이 처음부터 끝까지 제대로 돌아갔을 때다. 기능을 하나 추가하면 다른 데가 깨지는 일이 많아서 힘들었는데, 그래도 다 고치고 완성된 화면을 보니까 내가 직접 만들었다는 느낌이 들어서 좋았다.

이번에는 피그마로 디자인을 먼저 하고 그걸 코드로 옮기는 방식으로 작업했는데, 생각보다 피그마를 코드로 완벽히 옮기는 데에는 한계가 있다는 걸 깨달았다. 피그마에서는 원하는 자리에 그냥 놓으면 되지만, 코드에서는 화면 크기나 글자 길이에 따라 배치가 달라져서 똑같이 맞추기가 쉽지 않았다. 특히 웹 개발 상세 화면에서 카드를 부채꼴로 펼쳐 놓은 부분은 PC에서는 피그마랑 거의 똑같이 나왔는데, 화면이 좁아지니까 카드끼리 겹치고 잘려서 결국 모바일에서는 숨기는 걸로 타협했다. 디자인할 때부터 화면이 줄어들면 어떻게 될지까지 같이 생각해야 한다는 걸 배웠다.

AI는 디자인 조언을 받거나 오류 원인을 찾을 때 많이 썼다. 그냥 답만 복붙하기보다는 왜 이런 오류가 나는지 물어보면서 이해하려고 했고, 실제로 돌려 보면서 확인했다.

다음에는 이 프로젝트를 취업용 포트폴리오로 더 다듬어 보고 싶다. 부족한 기능도 채우고 디자인도 더 신경 써서 제대로 된 작품으로 만들어 보는 게 목표다.
