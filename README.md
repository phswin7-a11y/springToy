# SpringToy Project (스프링 토이 프로젝트)

이 프로젝트는 Spring Boot 3.2.5와 Java 21을 기반으로 한 게시판 시스템 토이 프로젝트입니다. 현대적인 백엔드 기술 스택을 활용하여 기본적인 CRUD와 인증 기능을 구현하였습니다.

## 🚀 기술 스택 (Tech Stack)

- **Framework**: Spring Boot 3.2.5
- **Language**: Java 21
- **Build Tool**: Gradle
- **Database**:
  - Main: MySQL 8.0
  - Cache: Redis
  - Migration: Flyway
- **Persistence**: Spring Data JPA, Querydsl (Type-safe 쿼리)
- **Security**: Spring Security, JWT (Json Web Token)
- **Documentation**: Springdoc OpenAPI (Swagger UI)
- **Utility**: Lombok, MapStruct (Object Mapping)
- **DevOps**: Docker, Docker Compose

## ✨ 주요 기능 (Key Features)

- **사용자 관리 (User)**: 회원가입, 로그인 (JWT 발급), 사용자 정보 수정/삭제
- **게시판 (Board)**: 게시글 작성, 조회(페이징 및 캐싱), 수정, 삭제
- **댓글 (Comment)**: 게시글별 댓글 작성 및 관리
- **인증 및 인가 (Security)**: JWT 기반의 Stateless 인증 체계 구축
- **성능 최적화**: Redis를 활용한 게시글 조회 캐싱 처리
- **DB 형상관리**: Flyway를 이용한 데이터베이스 스키마 자동 관리

## 🛠️ 실행 방법 (How to Run)

# 로컬에 설치하는방법 docker-compose up db redis -d

### 1. 로컬 실행 (Local)
- MySQL(3306 포트)과 Redis(6379 포트)가 설치되어 있어야 합니다.
- `src/main/resources/application.yml`의 DB 설정을 확인하세요.
```bash
./gradlew bootRun
```

### 2. Docker Compose 실행 (추천)
- Docker와 Docker Compose가 설치되어 있어야 합니다.
```bash
docker-compose up -d --build
```
- 이 명령어를 통해 DB(MySQL), Redis, Spring Boot 애플리케이션이 자동으로 설정 및 실행됩니다.

## 🌐 접속 방법 (How to Access)

애플리케이션이 실행된 후 다음 주소를 통해 접속 및 확인이 가능합니다.

- **Swagger UI (API 문서)**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
  - 모든 API 명세와 테스트를 GUI 환경에서 진행할 수 있습니다.
- **API Base URL**: `http://localhost:8080/api`
- **주요 Endpoint**:
  - 인증: `/api/auth/signup`, `/api/auth/login`
  - 게시판: `/api/boards`
  - 사용자: `/api/users`

## 📝 코드 리뷰 요약

전체적인 소스 코드는 계층형 아키텍처(Controller-Service-Repository)를 잘 따르고 있으며, Querydsl과 MapStruct 같은 도구들을 적재적소에 활용하여 유지보수성이 높게 설계되었습니다.

**확인 및 조치 사항:**
- **보안**: JWT를 이용한 인증 처리가 구현되어 있으며, 패스워드는 BCrypt로 암호화되어 저장됩니다.
- **확장성**: Querydsl을 통해 복잡한 쿼리 처리가 가능하며, Redis 캐싱을 통해 성능을 고려했습니다.
- **정확성**: Flyway를 통해 DB 스키마가 일관되게 관리됩니다.
- **버그 수정**: `CommentDTO`에 검증 어노테이션을 추가하고, 각 Controller의 `update` 및 `create` 메서드에 누락된 `@Valid` 어노테이션을 적용하여 데이터 무결성을 강화했습니다.

**개선 제안 (Area for Improvement):**
- **인가(Authorization) 체크**: 현재 게시글 수정/삭제 시 본인 여부를 확인하는 로직을 추가하면 더 안전한 서비스가 될 수 있습니다.
- **예외 처리**: `GlobalExceptionHandler`가 구현되어 있으나, 비즈니스 에러 상황에 따른 커스텀 예외 클래스들을 더 세분화하면 클라이언트 대응이 수월해집니다.
