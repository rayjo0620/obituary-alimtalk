# Spock Framework 사용 가이드

이 문서는 프로젝트에서 Spock Framework를 사용하여 테스트 코드를 작성하는 방법과 규칙을 설명합니다.

## 개요

Spock은 Groovy 언어 기반의 테스트 프레임워크로, `given-when-then` 구조를 통해 가독성 높은 테스트 코드를 작성할 수 있게 해줍니다. 프로젝트의 표준 테스트 프레임워크로 사용되며, 강력한 Mocking 및 Stubbing 기능을 내장하고 있습니다.

## 설정 (build.gradle)

프로젝트에 다음 설정이 포함되어 있습니다:

```gradle
plugins {
    id 'groovy'
}

dependencies {
    testImplementation 'org.spockframework:spock-core:2.3-groovy-4.0'
    testImplementation 'org.spockframework:spock-spring:2.3-groovy-4.0'
}
```

## 기본 구조

Spock 테스트는 `Specification` 클래스를 상속받아 작성합니다.

```groovy
import spock.lang.Specification

class MyFirstSpecification extends Specification {
    def "두 숫자를 더하면 합계가 반환된다"() {
        given: "두 숫자가 주어졌을 때"
        def a = 5
        def b = 10

        when: "두 숫자를 더하면"
        def result = a + b

        then: "결과는 15여야 한다"
        result == 15
    }
}
```

## 주요 블록

1. **given (또는 setup)**: 테스트에 필요한 데이터나 환경을 준비합니다.
2. **when**: 테스트하고자 하는 동작을 실행합니다.
3. **then**: 결과를 검증합니다. (assert 키워드 없이도 결과가 true여야 성공)
4. **expect**: `when`과 `then`을 합친 것과 같으며, 간단한 테스트에 사용됩니다.
5. **where**: 다양한 데이터를 한 번에 테스트할 때 사용합니다 (Data Driven Testing).
6. **cleanup**: 테스트 후 자원을 정리합니다.

## Spring Boot 통합 테스트

`@SpringBootTest`를 사용하여 Spring 컨텍스트를 로드한 테스트를 작성할 수 있습니다.

```groovy
@SpringBootTest
class UserUseCaseSpec extends Specification {

    @Autowired
    UserUseCase userUseCase

    def "사용자 ID로 사용자를 조회할 수 있다"() {
        given:
        def userId = 1L

        when:
        def response = userUseCase.getUser(userId)

        then:
        response != null
        response.id == userId
    }
}
```

## Mocking 및 Stubbing

Spock은 별도의 라이브러리(Mockito 등) 없이도 자체적으로 Mock을 생성할 수 있습니다.

```groovy
def "Mock을 사용한 테스트"() {
    given:
    def userRepository = Mock(UserRepository)
    def userService = new UserService(userRepository)

    and: "Stubbing 설정"
    userRepository.findById(1L) >> Optional.of(new User(id: 1L, name: "Test"))

    when:
    def user = userService.findUser(1L)

    then:
    user.name == "Test"
    1 * userRepository.findById(1L) // 메서드 호출 횟수 검증
}
```

## 규칙 및 권장사항

1. **파일명**: `*Spec.groovy` 형식을 사용합니다.
2. **위치**: `src/test/groovy` 패키지 경로 아래에 위치시킵니다.
3. **설명**: `def "..."()` 메서드 명에 한글을 사용하여 테스트 목적을 명확히 설명합니다.
4. **Given-When-Then**: 가급적 이 구조를 엄격히 준수하여 가독성을 높입니다.
5. **검증**: `then` 블록에서 한 줄에 하나의 검증만 수행하는 것이 가독성에 좋습니다.

## 참고 자료

- [Spock Framework 공식 문서](https://spockframework.org/spock/docs/2.3/index.html)
- [Groovy 공식 문서](https://groovy-lang.org/documentation.html)