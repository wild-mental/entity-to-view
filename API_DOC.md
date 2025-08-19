# Question Stats API Documentation

영어 학습 앱의 문제별 통계 정보를 조회하는 REST API 문서입니다.

## Base URL
```
http://localhost:8080/api/question-stats
```

## 응답 데이터 구조

### QuestionStatsView
```json
{
  "questionId": 1,
  "questionType": "FILL_IN_BLANK",
  "category": "TRAVEL",
  "difficultyLevel": "A",
  "totalSolveCount": 150,
  "correctSolveCount": 120,
  "correctRate": 0.8000,
  "avgSolveAttemptsPerUser": 2.5,
  "distinctUserCount": 60
}
```

### 필드 설명
- `questionId`: 문제 고유 ID
- `questionType`: 문제 유형 (`FILL_IN_BLANK`, `SYNONYM_FINDING`, `SUBJECTIVE`)
- `category`: 카테고리 (`TRAVEL`, `BUSINESS`, `DAILY_LIFE`, `LEARNING`)
- `difficultyLevel`: 난이도 (`A`, `B`, `C`)
- `totalSolveCount`: 문제별 총 풀이 횟수
- `correctSolveCount`: 문제별 총 정답 횟수
- `correctRate`: 문제별 정답률 (0.0 ~ 1.0)
- `avgSolveAttemptsPerUser`: 사용자당 평균 풀이 시도 횟수
- `distinctUserCount`: 문제를 푼 순 사용자 수

## API 엔드포인트

### 1. 기본 조회 API

#### 1.1 모든 문제 통계 조회
```http
GET /api/question-stats
```

**응답 예시:**
```json
[
  {
    "questionId": 1,
    "questionType": "FILL_IN_BLANK",
    "category": "TRAVEL",
    "difficultyLevel": "A",
    "totalSolveCount": 150,
    "correctSolveCount": 120,
    "correctRate": 0.8000,
    "avgSolveAttemptsPerUser": 2.5,
    "distinctUserCount": 60
  }
]
```

#### 1.2 특정 문제 통계 조회
```http
GET /api/question-stats/{questionId}
```

**경로 파라미터:**
- `questionId` (Long): 조회할 문제의 ID

**응답:**
- 200: 문제 통계 데이터
- 404: 해당 문제가 존재하지 않음

### 2. 필터링 API

#### 2.1 문제 유형별 통계 조회
```http
GET /api/question-stats/by-type/{questionType}
```

**경로 파라미터:**
- `questionType` (String): 문제 유형
  - `FILL_IN_BLANK`: 빈칸 추론
  - `SYNONYM_FINDING`: 동의어 찾기
  - `SUBJECTIVE`: 주관식 문제

**예시:**
```http
GET /api/question-stats/by-type/FILL_IN_BLANK
```

#### 2.2 카테고리별 통계 조회
```http
GET /api/question-stats/by-category/{category}
```

**경로 파라미터:**
- `category` (String): 카테고리
  - `TRAVEL`: 여행
  - `BUSINESS`: 비즈니스
  - `DAILY_LIFE`: 일상
  - `LEARNING`: 학습

**예시:**
```http
GET /api/question-stats/by-category/TRAVEL
```

#### 2.3 난이도별 통계 조회
```http
GET /api/question-stats/by-difficulty/{difficultyLevel}
```

**경로 파라미터:**
- `difficultyLevel` (String): 난이도
  - `A`: 초급
  - `B`: 중급
  - `C`: 고급

**예시:**
```http
GET /api/question-stats/by-difficulty/A
```

#### 2.4 정답률 범위로 통계 조회
```http
GET /api/question-stats/by-correct-rate?minRate={minRate}&maxRate={maxRate}
```

**쿼리 파라미터:**
- `minRate` (Double): 최소 정답률 (0.0 ~ 1.0)
- `maxRate` (Double): 최대 정답률 (0.0 ~ 1.0)

**예시:**
```http
GET /api/question-stats/by-correct-rate?minRate=0.5&maxRate=0.8
```

#### 2.5 인기 문제 조회
```http
GET /api/question-stats/popular?minSolveCount={minSolveCount}
```

**쿼리 파라미터:**
- `minSolveCount` (Long, 기본값: 10): 최소 풀이 횟수

**예시:**
```http
GET /api/question-stats/popular?minSolveCount=50
```

#### 2.6 복합 필터링 (문제 유형 + 카테고리)
```http
GET /api/question-stats/filter?questionType={type}&category={category}
```

**쿼리 파라미터:**
- `questionType` (String): 문제 유형
- `category` (String): 카테고리

**예시:**
```http
GET /api/question-stats/filter?questionType=FILL_IN_BLANK&category=TRAVEL
```

### 3. 정렬 및 페이징 API

#### 3.1 정답률순 정렬 조회
```http
GET /api/question-stats/sorted/correct-rate?page={page}&size={size}
```

**쿼리 파라미터:**
- `page` (Integer, 기본값: 0): 페이지 번호 (0부터 시작)
- `size` (Integer, 기본값: 20): 페이지 크기

**응답 예시:**
```json
{
  "content": [...],
  "pageable": {
    "sort": {
      "sorted": true,
      "unsorted": false
    },
    "pageNumber": 0,
    "pageSize": 20
  },
  "totalElements": 100,
  "totalPages": 5,
  "last": false,
  "first": true,
  "numberOfElements": 20
}
```

#### 3.2 총 풀이 횟수순 정렬 조회
```http
GET /api/question-stats/sorted/solve-count?page={page}&size={size}
```

**쿼리 파라미터:**
- `page` (Integer, 기본값: 0): 페이지 번호
- `size` (Integer, 기본값: 20): 페이지 크기

### 4. 분석 API

#### 4.1 어려운 문제 분석
```http
GET /api/question-stats/difficult?maxCorrectRate={rate}&minSolveCount={count}
```

**쿼리 파라미터:**
- `maxCorrectRate` (Double, 기본값: 0.5): 최대 정답률
- `minSolveCount` (Long, 기본값: 5): 최소 풀이 횟수

**설명:** 정답률이 낮고 풀이 횟수가 많은 문제들을 조회합니다.

**예시:**
```http
GET /api/question-stats/difficult?maxCorrectRate=0.3&minSolveCount=10
```

#### 4.2 카테고리별 평균 정답률
```http
GET /api/question-stats/analytics/category-average
```

**응답 예시:**
```json
{
  "TRAVEL": 0.7500,
  "BUSINESS": 0.6800,
  "DAILY_LIFE": 0.8200,
  "LEARNING": 0.7100
}
```

#### 4.3 난이도별 평균 정답률
```http
GET /api/question-stats/analytics/difficulty-average
```

**응답 예시:**
```json
{
  "A": 0.8500,
  "B": 0.7200,
  "C": 0.5800
}
```

#### 4.4 문제 유형별 총 풀이 횟수
```http
GET /api/question-stats/analytics/type-total
```

**응답 예시:**
```json
{
  "FILL_IN_BLANK": 15000,
  "SYNONYM_FINDING": 12000,
  "SUBJECTIVE": 8000
}
```

#### 4.5 통계 요약 정보
```http
GET /api/question-stats/summary
```

**응답 예시:**
```json
{
  "totalQuestions": 250,
  "averageCorrectRate": 0.7300,
  "totalSolveCount": 35000,
  "totalCorrectCount": 25550,
  "mostSolvedQuestion": {
    "questionId": 15,
    "questionType": "FILL_IN_BLANK",
    "category": "DAILY_LIFE",
    "difficultyLevel": "A",
    "totalSolveCount": 500,
    "correctSolveCount": 420,
    "correctRate": 0.8400,
    "avgSolveAttemptsPerUser": 3.2,
    "distinctUserCount": 156
  },
  "highestCorrectRateQuestion": {
    "questionId": 42,
    "questionType": "SYNONYM_FINDING",
    "category": "LEARNING",
    "difficultyLevel": "A",
    "totalSolveCount": 200,
    "correctSolveCount": 190,
    "correctRate": 0.9500,
    "avgSolveAttemptsPerUser": 1.8,
    "distinctUserCount": 111
  }
}
```

### 5. 메타데이터 API

#### 5.1 사용 가능한 문제 유형 목록
```http
GET /api/question-stats/enums/question-types
```

**응답 예시:**
```json
["FILL_IN_BLANK", "SYNONYM_FINDING", "SUBJECTIVE"]
```

#### 5.2 사용 가능한 카테고리 목록
```http
GET /api/question-stats/enums/categories
```

**응답 예시:**
```json
["TRAVEL", "BUSINESS", "DAILY_LIFE", "LEARNING"]
```

#### 5.3 사용 가능한 난이도 목록
```http
GET /api/question-stats/enums/difficulty-levels
```

**응답 예시:**
```json
["A", "B", "C"]
```

## 에러 응답

### 400 Bad Request
잘못된 파라미터 값이 전달된 경우

### 404 Not Found
요청한 리소스가 존재하지 않는 경우

### 500 Internal Server Error
서버 내부 오류가 발생한 경우

## 사용 예시

### 1. 여행 카테고리의 초급 문제들 중 정답률이 높은 순으로 조회
```http
GET /api/question-stats/filter?questionType=FILL_IN_BLANK&category=TRAVEL
```

### 2. 정답률이 30% 이하이고 10번 이상 풀린 어려운 문제들 조회
```http
GET /api/question-stats/difficult?maxCorrectRate=0.3&minSolveCount=10
```

### 3. 가장 인기 있는 문제들 조회 (100번 이상 풀린 문제)
```http
GET /api/question-stats/popular?minSolveCount=100
```

### 4. 정답률 80% 이상인 문제들 조회
```http
GET /api/question-stats/by-correct-rate?minRate=0.8&maxRate=1.0
```

### 5. 페이징을 사용하여 정답률 순으로 상위 10개 문제 조회
```http
GET /api/question-stats/sorted/correct-rate?page=0&size=10
```

## 주의사항

1. 모든 정답률 값은 0.0 ~ 1.0 범위입니다.
2. 페이지 번호는 0부터 시작합니다.
3. enum 값들은 대소문자를 구분하지 않습니다 (API에서 자동으로 대문자로 변환).
4. CORS가 모든 오리진에 대해 허용되어 있습니다.
