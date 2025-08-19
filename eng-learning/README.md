# QuestionAnswer Spring Boot Application

이 프로젝트는 question_answer 스키마에 맞는 Spring Boot REST API 애플리케이션입니다.

## 프로젝트 구조

```
src/main/java/entity/view/sample/eng_learning/
├── EngLearningApplication.java              # 메인 애플리케이션 클래스
├── entity/
│   ├── Question.java                       # Question 엔티티 클래스
│   └── QuestionAnswer.java                 # QuestionAnswer 엔티티 클래스
├── repository/
│   ├── QuestionRepository.java             # Question 데이터 액세스 레이어
│   └── QuestionAnswerRepository.java       # QuestionAnswer 데이터 액세스 레이어
├── service/
│   ├── QuestionService.java                # Question 비즈니스 로직 레이어
│   └── QuestionAnswerService.java          # QuestionAnswer 비즈니스 로직 레이어
└── controller/
    ├── QuestionController.java             # Question REST API 컨트롤러
    └── QuestionAnswerController.java       # QuestionAnswer REST API 컨트롤러
```

## 데이터베이스 스키마

> **DDL 스크립트**: `src/main/resources/schema.sql` 파일에 컬럼 코멘트가 포함된 완전한 DDL이 제공됩니다.

### Question 테이블
```sql
CREATE TABLE question (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '문제 고유 ID',
    question_type VARCHAR(50) NOT NULL COMMENT '문제 유형 (빈칸 추론, 동의어 찾기, 주관식 문제)',
    category VARCHAR(50) NOT NULL COMMENT '카테고리 (여행, 비즈니스, 일상, 학습)',
    difficulty_level VARCHAR(10) NOT NULL COMMENT '난이도 (A-B-C)',
    question_sentence VARCHAR(1000) NOT NULL COMMENT '문제 문장 (빈칸 표시, 밑줄 표시, 표시 없음)',
    answer_options VARCHAR(500) COMMENT '선택지 정답 (빈칸 정답, 동의어 정답, 정답 없음)',
    answer_written VARCHAR(500) COMMENT '주관식 정답',
    explanation VARCHAR(1000) COMMENT '문제 해설'
) COMMENT '영어 학습 문제 테이블';
```

#### Question 필드 설명
- `id`: 자동 증가하는 기본 키
- `question_type`: 문제 유형 (FILL_IN_BLANK, SYNONYM_FINDING, SUBJECTIVE)
- `category`: 카테고리 (TRAVEL, BUSINESS, DAILY_LIFE, LEARNING)
- `difficulty_level`: 난이도 (A, B, C)
- `question_sentence`: 문제 문장
- `answer_options`: 선택지 정답 (쉼표로 구분)
- `answer_written`: 주관식 정답
- `explanation`: 문제 해설

### QuestionAnswer 테이블
```sql
CREATE TABLE question_answer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '답변 고유 ID',
    user_id BIGINT NOT NULL COMMENT '사용자 ID',
    question_id BIGINT NOT NULL COMMENT '문제 ID (Question 테이블 참조)',
    timestamp DATETIME(6) NOT NULL COMMENT '답변 제출 시간',
    session_type VARCHAR(255) NOT NULL COMMENT '세션 타입 (MAIN: 메인, REPEAT: 반복, INCORRECT: 오답)',
    solve_count INT NOT NULL COMMENT '풀이 횟수',
    answer_submitted VARCHAR(1000) NOT NULL COMMENT '제출된 답변 내용',
    is_correct BOOLEAN NOT NULL COMMENT '정답 여부 (true: 정답, false: 오답)',
    FOREIGN KEY (question_id) REFERENCES question(id) ON DELETE CASCADE
) COMMENT '사용자 답변 기록 테이블';
```

#### QuestionAnswer 필드 설명
- `id`: 자동 증가하는 기본 키
- `user_id`: 사용자 ID
- `question_id`: 문제 ID (Question 테이블 참조)
- `timestamp`: 답변 제출 시간
- `session_type`: 세션 타입 (MAIN, REPEAT, INCORRECT)
- `solve_count`: 풀이 횟수
- `answer_submitted`: 제출된 답변 내용
- `is_correct`: 정답 여부

## 환경 설정

### 1. MySQL 데이터베이스 설정
```sql
-- 데이터베이스 생성
CREATE DATABASE eng_learning;

-- 사용자 권한 설정 (필요시)
GRANT ALL PRIVILEGES ON eng_learning.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### 2. application.properties 설정
현재 설정:
- MySQL 서버: localhost:3320
- 데이터베이스: eng_learning
- 사용자명: root
- 비밀번호: root

필요시 `src/main/resources/application.properties`에서 데이터베이스 연결 정보를 수정하세요.

### 3. 초기 더미 데이터 자동 설정
애플리케이션은 시작할 때 자동으로 초기 더미 데이터를 생성합니다:

- **파일 위치**: `src/main/resources/data.sql`
- **Question 데이터**: 20건의 문제 데이터
- **QuestionAnswer 데이터**: 20건의 답변 데이터
- **생성 조건**: 각 테이블에 데이터가 없을 때만 실행
- **Question 포함 내용**:
  - 모든 문제 유형 (빈칸 추론, 동의어 찾기, 주관식)
  - 다양한 카테고리 (여행, 비즈니스, 일상, 학습)
  - 다양한 난이도 (A, B, C)
  - 실제적인 영어 학습 문제들
- **QuestionAnswer 포함 내용**:
  - 다양한 사용자 ID (1~7)
  - 모든 세션 타입 (MAIN, REPEAT, INCORRECT)
  - Question과 연결된 답변 데이터
  - 정답/오답 사례

**설정 옵션**:
- `spring.sql.init.mode=always`: 항상 SQL 스크립트 실행
- `spring.jpa.defer-datasource-initialization=true`: JPA 테이블 생성 후 SQL 실행
- `spring.sql.init.continue-on-error=true`: 오류 발생 시에도 계속 진행

초기 데이터를 비활성화하려면 `application.properties`에서 `spring.sql.init.mode=never`로 설정하세요.

## 애플리케이션 실행

### 1. Gradle을 사용한 실행
```bash
./gradlew bootRun
```

### 2. JAR 파일 빌드 및 실행
```bash
./gradlew build
java -jar build/libs/eng-learning-0.0.1-SNAPSHOT.jar
```

애플리케이션은 기본적으로 `http://localhost:8080`에서 실행됩니다.

## API 엔드포인트

### Question API

#### 기본 CRUD 작업

##### 1. 모든 문제 조회
```http
GET /api/questions
```

##### 2. ID로 문제 조회
```http
GET /api/questions/{id}
```

##### 3. 새 문제 생성
```http
POST /api/questions
Content-Type: application/json

{
    "questionType": "FILL_IN_BLANK",
    "category": "LEARNING",
    "difficultyLevel": "A",
    "questionSentence": "The capital of Japan is ______.",
    "answerOptions": "Tokyo,Osaka,Kyoto,Yokohama",
    "answerWritten": "Tokyo",
    "explanation": "Tokyo is the capital city of Japan."
}
```

##### 4. 문제 업데이트
```http
PUT /api/questions/{id}
Content-Type: application/json

{
    "questionType": "SYNONYM_FINDING",
    "category": "BUSINESS",
    "difficultyLevel": "B",
    "questionSentence": "Find a synonym for 'important'",
    "answerOptions": "significant,trivial,small,quiet",
    "answerWritten": "significant",
    "explanation": "Significant and important have similar meanings."
}
```

##### 5. 문제 삭제
```http
DELETE /api/questions/{id}
```

#### 조회 기능

##### 문제 유형별 조회
```http
GET /api/questions/type/{questionType}
# questionType: FILL_IN_BLANK, SYNONYM_FINDING, SUBJECTIVE
```

##### 카테고리별 조회
```http
GET /api/questions/category/{category}
# category: TRAVEL, BUSINESS, DAILY_LIFE, LEARNING
```

##### 난이도별 조회
```http
GET /api/questions/difficulty/{difficultyLevel}
# difficultyLevel: A, B, C
```

##### 복합 조건 조회
```http
# 문제 유형 + 카테고리
GET /api/questions/type/{questionType}/category/{category}

# 문제 유형 + 난이도
GET /api/questions/type/{questionType}/difficulty/{difficultyLevel}

# 카테고리 + 난이도
GET /api/questions/category/{category}/difficulty/{difficultyLevel}

# 문제 유형 + 카테고리 + 난이도
GET /api/questions/type/{questionType}/category/{category}/difficulty/{difficultyLevel}
```

##### 키워드 검색
```http
GET /api/questions/search?keyword=capital
```

##### 랜덤 문제 조회
```http
# 기본 5개 문제
GET /api/questions/random

# 특정 개수 문제
GET /api/questions/random?limit=10

# 특정 조건의 랜덤 문제
GET /api/questions/random/category/{category}/difficulty/{difficultyLevel}?limit=5
```

#### 통계 기능

##### 문제 유형별 개수
```http
GET /api/questions/stats/by-type
```

##### 카테고리별 개수
```http
GET /api/questions/stats/by-category
```

##### 난이도별 개수
```http
GET /api/questions/stats/by-difficulty
```

##### 특정 조건별 개수
```http
GET /api/questions/stats/category/{category}/difficulty/{difficultyLevel}/count
```

##### 전체 문제 개수
```http
GET /api/questions/stats/total-count
```

### QuestionAnswer API

#### 기본 CRUD 작업

#### 1. 모든 답변 조회
```http
GET /api/question-answers
```

#### 2. ID로 답변 조회
```http
GET /api/question-answers/{id}
```

#### 3. 새 답변 생성
```http
POST /api/question-answers
Content-Type: application/json

{
    "userId": 1,
    "sessionType": "MAIN",
    "solveCount": 1,
    "answerSubmitted": "My answer",
    "isCorrect": true
}
```

#### 4. 답변 업데이트
```http
PUT /api/question-answers/{id}
Content-Type: application/json

{
    "userId": 1,
    "timestamp": "2024-01-15T10:30:00",
    "sessionType": "REPEAT",
    "solveCount": 2,
    "answerSubmitted": "Updated answer",
    "isCorrect": false
}
```

#### 5. 답변 삭제
```http
DELETE /api/question-answers/{id}
```

### 조회 기능

#### 사용자별 조회
```http
GET /api/question-answers/user/{userId}
```

#### 세션 타입별 조회
```http
GET /api/question-answers/session-type/{sessionType}
# sessionType: MAIN, REPEAT, INCORRECT
```

#### 사용자별 + 세션 타입별 조회
```http
GET /api/question-answers/user/{userId}/session-type/{sessionType}
```

#### 정답/오답별 조회
```http
GET /api/question-answers/correctness/{isCorrect}
# isCorrect: true 또는 false
```

#### 사용자별 정답/오답 조회
```http
GET /api/question-answers/user/{userId}/correctness/{isCorrect}
```

#### 특정 기간 내 답변 조회
```http
GET /api/question-answers/date-range?startDate=2024-01-01T00:00:00&endDate=2024-01-31T23:59:59
```

#### 사용자별 특정 기간 내 답변 조회
```http
GET /api/question-answers/user/{userId}/date-range?startDate=2024-01-01T00:00:00&endDate=2024-01-31T23:59:59
```

#### 사용자별 최근 답변 조회 (시간순 내림차순)
```http
GET /api/question-answers/user/{userId}/recent
```

#### 풀이 횟수별 조회 (지정된 횟수보다 많이 푼 문제)
```http
GET /api/question-answers/solve-count/{minSolveCount}
```

### 통계 기능

#### 사용자별 정답률 조회
```http
GET /api/question-answers/user/{userId}/accuracy
```

#### 사용자별 세션 타입별 답변 개수 조회
```http
GET /api/question-answers/user/{userId}/session-type/{sessionType}/count
```

## 테스트용 샘플 데이터 생성

### 1. API를 통한 샘플 데이터 생성
```http
POST /api/question-answers/sample-data
```

이 엔드포인트는 3개의 샘플 데이터를 자동으로 생성합니다:
- 사용자 1, MAIN 세션, 정답
- 사용자 1, REPEAT 세션, 오답  
- 사용자 2, INCORRECT 세션, 정답

### 2. 수동 데이터 생성 예제

#### cURL을 사용한 데이터 생성
```bash
# 첫 번째 답변 생성
curl -X POST http://localhost:8080/api/question-answers \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "sessionType": "MAIN",
    "solveCount": 1,
    "answerSubmitted": "The answer is A",
    "isCorrect": true
  }'

# 두 번째 답변 생성
curl -X POST http://localhost:8080/api/question-answers \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 2,
    "sessionType": "REPEAT",
    "solveCount": 3,
    "answerSubmitted": "I think it is B",
    "isCorrect": false
  }'
```

## 테스트 시나리오

### 1. 초기 데이터 확인 및 조회

#### Question 데이터 확인
```bash
# 모든 문제 조회 (자동 생성된 20건 확인)
curl http://localhost:8080/api/questions

# 특정 문제 조회
curl http://localhost:8080/api/questions/1

# 문제 유형별 조회
curl http://localhost:8080/api/questions/type/FILL_IN_BLANK

# 카테고리별 조회
curl http://localhost:8080/api/questions/category/LEARNING

# 난이도별 조회
curl http://localhost:8080/api/questions/difficulty/A

# 전체 문제 개수 확인
curl http://localhost:8080/api/questions/stats/total-count
```

#### QuestionAnswer 데이터 확인
```bash
# 모든 답변 조회 (자동 생성된 20건 확인)
curl http://localhost:8080/api/question-answers

# 사용자별 데이터 확인
curl http://localhost:8080/api/question-answers/user/1
curl http://localhost:8080/api/question-answers/user/2

# 사용자 1의 정답률 조회
curl http://localhost:8080/api/question-answers/user/1/accuracy

# 총 답변 데이터 개수 확인 (총 20건이어야 함)
curl http://localhost:8080/api/question-answers | jq length
```

### 2. 추가 샘플 데이터 생성 (선택사항)
```bash
# 추가 샘플 데이터 생성 (API를 통해 3건 더 추가)
curl -X POST http://localhost:8080/api/question-answers/sample-data
```

### 3. 세션 타입별 분석
```bash
# MAIN 세션 답변들 조회
curl http://localhost:8080/api/question-answers/session-type/MAIN

# 사용자 1의 REPEAT 세션 답변 개수 조회
curl http://localhost:8080/api/question-answers/user/1/session-type/REPEAT/count
```

### 4. 정답/오답 분석
```bash
# 모든 정답 조회
curl http://localhost:8080/api/question-answers/correctness/true

# 사용자 1의 오답만 조회
curl http://localhost:8080/api/question-answers/user/1/correctness/false
```

## 개발 팁

### 1. 데이터베이스 테이블 자동 생성
애플리케이션 실행 시 `spring.jpa.hibernate.ddl-auto=update` 설정으로 인해 테이블이 자동으로 생성됩니다.

### 2. SQL 로깅 확인
`application.properties`에서 SQL 로깅이 활성화되어 있어 실행되는 쿼리를 콘솔에서 확인할 수 있습니다.

### 3. 추가 기능 확장
- 페이징 처리: `Pageable` 파라미터 추가
- 정렬 기능: `Sort` 파라미터 추가
- 검색 기능: QueryDSL 또는 Specification 사용
- 캐싱: `@Cacheable` 어노테이션 추가

## 문제 해결

### 1. 데이터베이스 연결 오류
- MySQL 서비스가 실행 중인지 확인
- 데이터베이스 사용자 권한 확인
- 포트 번호 확인 (기본 3306)

### 2. 테이블 생성 오류
- MySQL 사용자에게 CREATE, ALTER 권한이 있는지 확인
- 데이터베이스가 존재하는지 확인

### 3. API 호출 오류
- 애플리케이션이 정상적으로 시작되었는지 확인
- 포트 8080이 사용 중이 아닌지 확인
- JSON 형식이 올바른지 확인
