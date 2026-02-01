# 프로젝트 설정 가이드 (Setup Guide)

이 문서는 `obituary-alimtalk` 프로젝트의 로컬 개발 환경 설정 및 프로젝트 구조에 대해 설명합니다.

## 1. 요구 사항 (Prerequisites)

- Java 21 (JDK 21)
- MariaDB 10.x 이상
- Gradle 8.x 이상 (또는 `./gradlew` 사용)

## 2. 로컬 환경 설정 (Local Setup)

### 데이터베이스 설정
1. MariaDB에 `obituary_alimtalk` 데이터베이스를 생성합니다.
   ```sql
   CREATE DATABASE obituary_alimtalk CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. `src/main/resources/application-local.yml` 파일에서 DB 접속 정보를 확인합니다. (비밀번호 등 수정 필요 시 수정)

### 프로젝트 빌드 및 실행
```bash
./gradlew clean build
./gradlew bootRun
```

## 3. 프로젝트 구조 (Project Structure)

- `src/main/java/net/si/obituaryalimtalk/common`: 공통 모듈 (AOP, Config, Exception, DTO 등)
- `src/main/java/net/si/obituaryalimtalk/{domain}`: 도메인별 Bounded Context (DDD 기반)
- `docs/`: 프로젝트 문서 및 가이드라인

