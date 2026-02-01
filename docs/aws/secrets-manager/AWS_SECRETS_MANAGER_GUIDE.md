# AWS Secrets Manager 운영 가이드

이 문서는 프로젝트에서 AWS Secrets Manager를 연동하고 운영하는 통합 가이드를 제공합니다.

## 1. 개요
프로젝트는 **Spring Cloud AWS Config Import** 방식을 사용하여 애플리케이션 시작 시점에 Secret을 로드합니다.

## 2. 네이밍 규칙 (AWS 공식 컨벤션)
모든 Secret 패스는 다음 형식을 따릅니다:
`{project-name}/{env}/{scope}/{component}/{secret-type}`

### 2.1 주요 항목별 값
- **env**: `local`, `dev`, `stg`, `prod`
- **scope**: `common` (공유), `service` (전용), `batch`, `admin`
- **component**: `database`, `redis`, `s3`, `external/kakao`, `internal/auth` 등
- **secret-type**: `credentials`, `api-key`, `jwt-secret`, `encryption-key` 등

### 2.2 패스 예시
- `obituary-alimtalk/stg/common/database/credentials`
- `obituary-alimtalk/prod/service/payment/external/kakao/api-key`

## 3. Spring Cloud AWS 연동 설정

### 3.1 의존성 (build.gradle)
```gradle
dependencies {
    implementation 'io.awspring.cloud:spring-cloud-aws-starter-secrets-manager'
}
```

### 3.2 Config Import 설정 (application-{env}.yml)
```yaml
spring:
  config:
    import:
      # Config Import 방식 (spring.datasource.* 키를 Spring Property로 매핑)
      - aws-secretsmanager:obituary-alimtalk/${spring.profiles.active}/common/database/credentials
```

### 3.3 Secret JSON 구조 (Database 예시)
```json
{
  "spring.datasource.url": "jdbc:mariadb://db.example.com:3306/mydb",
  "spring.datasource.username": "admin",
  "spring.datasource.password": "password"
}
```
**중요**: Secret의 키 이름이 그대로 Spring Property로 매핑되므로, `spring.datasource.*` 형식을 권장합니다.

## 4. 외부 API 설정 관리 전략

### 4.1 Config Import 방식 (권장)
고정된 외부 API 설정은 시작 시점에 로드하여 `@ConfigurationProperties`로 바인딩합니다.

**Secret JSON:**
```json
{
  "api.kakao.client-id": "your-id",
  "api.kakao.base-url": "https://kapi.kakao.com"
}
```

**코드 사용:**
```java
@ConfigurationProperties(prefix = "api.kakao")
@Component
@Getter @Setter
public class KakaoApiProperties {
    private String clientId;
    private String baseUrl;
}
```

## 5. Secret 분리 기준 (AWS + DDD)
- **가장 민감한 기능**을 기준으로 소유 도메인을 결정합니다.
- 계좌 인증과 이체가 동일한 DB를 사용한다면 Secret은 하나만 두되, 소유 도메인(`internal/auth`)에 귀속시킵니다.

## 6. 문제 해결
- **Secret을 찾을 수 없는 경우**: 이름 규칙 및 활성 프로파일(`${spring.profiles.active}`)을 확인하세요.
- **Property가 null인 경우**: Secret JSON의 키 이름과 `@Value` 또는 프로퍼티 매핑 이름이 일치하는지 확인하세요.