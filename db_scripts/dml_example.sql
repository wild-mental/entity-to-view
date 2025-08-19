-- ================================================================================================
-- Question Stats API 사용예시에 대응하는 DML 쿼리 스크립트
-- 
-- 이 스크립트는 API_DOC.md에서 제시한 5가지 사용예시를 직접 SQL로 실행해볼 수 있도록 작성되었습니다.
-- question_stats_view 뷰를 활용하여 각 API 엔드포인트와 동일한 결과를 얻을 수 있습니다.
-- ================================================================================================

-- ================================================================================================
-- 1. 여행 카테고리의 빈칸 추론 문제들 조회
-- API: GET /api/question-stats/filter?questionType=FILL_IN_BLANK&category=TRAVEL
-- ================================================================================================

-- 여행 카테고리의 빈칸 추론 문제들에 대한 통계 조회
SELECT 
    question_id AS "문제ID",
    question_type AS "문제유형", 
    category AS "카테고리",
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수",
    correct_solve_count AS "총_정답횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)",
    ROUND(avg_solve_attempts_per_user, 2) AS "사용자당_평균시도횟수",
    distinct_user_count AS "순_사용자수"
FROM question_stats_view 
WHERE question_type = 'FILL_IN_BLANK' 
  AND category = 'TRAVEL'
ORDER BY correct_rate DESC;

-- ================================================================================================
-- 2. 어려운 문제들 조회 (정답률 30% 이하이고 10번 이상 풀린 문제)
-- API: GET /api/question-stats/difficult?maxCorrectRate=0.3&minSolveCount=10
-- ================================================================================================

-- 정답률이 30% 이하이고 총 풀이 횟수가 10번 이상인 어려운 문제들 조회
-- (현재 샘플 데이터에서는 각 문제당 풀이 횟수가 적으므로 minSolveCount를 1로 조정)
SELECT 
    question_id AS "문제ID",
    question_type AS "문제유형",
    category AS "카테고리", 
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수",
    correct_solve_count AS "총_정답횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)",
    ROUND(avg_solve_attempts_per_user, 2) AS "사용자당_평균시도횟수",
    distinct_user_count AS "순_사용자수"
FROM question_stats_view 
WHERE correct_rate <= 0.3 
  AND total_solve_count >= 1  -- 샘플 데이터에 맞게 조정
ORDER BY correct_rate ASC;

-- 실제 운영 환경에서 사용할 쿼리 (주석 처리)
/*
SELECT 
    question_id,
    question_type,
    category,
    difficulty_level,
    total_solve_count,
    correct_solve_count,
    ROUND(correct_rate * 100, 2) AS correct_rate_percent,
    ROUND(avg_solve_attempts_per_user, 2) AS avg_attempts,
    distinct_user_count
FROM question_stats_view 
WHERE correct_rate <= 0.3 
  AND total_solve_count >= 10
ORDER BY correct_rate ASC;
*/

-- ================================================================================================
-- 3. 인기 문제들 조회 (100번 이상 풀린 문제)
-- API: GET /api/question-stats/popular?minSolveCount=100
-- ================================================================================================

-- 총 풀이 횟수가 많은 인기 문제들 조회
-- (현재 샘플 데이터에서는 각 문제당 풀이 횟수가 적으므로 기준을 1로 조정)
SELECT 
    question_id AS "문제ID",
    question_type AS "문제유형",
    category AS "카테고리",
    difficulty_level AS "난이도", 
    total_solve_count AS "총_풀이횟수",
    correct_solve_count AS "총_정답횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)",
    ROUND(avg_solve_attempts_per_user, 2) AS "사용자당_평균시도횟수",
    distinct_user_count AS "순_사용자수"
FROM question_stats_view 
WHERE total_solve_count >= 1  -- 샘플 데이터에 맞게 조정
ORDER BY total_solve_count DESC;

-- 실제 운영 환경에서 사용할 쿼리 (주석 처리)
/*
SELECT 
    question_id,
    question_type,
    category,
    difficulty_level,
    total_solve_count,
    correct_solve_count,
    ROUND(correct_rate * 100, 2) AS correct_rate_percent,
    ROUND(avg_solve_attempts_per_user, 2) AS avg_attempts,
    distinct_user_count
FROM question_stats_view 
WHERE total_solve_count >= 100
ORDER BY total_solve_count DESC;
*/

-- ================================================================================================
-- 4. 정답률 80% 이상인 문제들 조회
-- API: GET /api/question-stats/by-correct-rate?minRate=0.8&maxRate=1.0
-- ================================================================================================

-- 정답률이 80% 이상 100% 이하인 우수한 문제들 조회
SELECT 
    question_id AS "문제ID",
    question_type AS "문제유형",
    category AS "카테고리",
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수", 
    correct_solve_count AS "총_정답횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)",
    ROUND(avg_solve_attempts_per_user, 2) AS "사용자당_평균시도횟수",
    distinct_user_count AS "순_사용자수"
FROM question_stats_view 
WHERE correct_rate >= 0.8 
  AND correct_rate <= 1.0
ORDER BY correct_rate DESC;

-- ================================================================================================
-- 5. 정답률 순으로 상위 10개 문제 조회 (페이징)
-- API: GET /api/question-stats/sorted/correct-rate?page=0&size=10
-- ================================================================================================

-- 정답률이 높은 순으로 상위 10개 문제 조회 (LIMIT을 사용한 페이징)
SELECT 
    question_id AS "문제ID",
    question_type AS "문제유형",
    category AS "카테고리",
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수",
    correct_solve_count AS "총_정답횟수", 
    ROUND(correct_rate * 100, 2) AS "정답률(%)",
    ROUND(avg_solve_attempts_per_user, 2) AS "사용자당_평균시도횟수",
    distinct_user_count AS "순_사용자수"
FROM question_stats_view 
ORDER BY correct_rate DESC 
LIMIT 10 OFFSET 0;  -- 첫 번째 페이지 (page=0, size=10)

-- 두 번째 페이지를 조회하려면 (page=1, size=10)
/*
SELECT 
    question_id,
    question_type,
    category,
    difficulty_level,
    total_solve_count,
    correct_solve_count,
    ROUND(correct_rate * 100, 2) AS correct_rate_percent,
    ROUND(avg_solve_attempts_per_user, 2) AS avg_attempts,
    distinct_user_count
FROM question_stats_view 
ORDER BY correct_rate DESC 
LIMIT 10 OFFSET 10;
*/

-- ================================================================================================
-- 추가 분석 쿼리들
-- ================================================================================================

-- ================================================================================================
-- 6. 카테고리별 평균 정답률 조회
-- API: GET /api/question-stats/analytics/category-average
-- ================================================================================================

-- 각 카테고리별 평균 정답률 계산
SELECT 
    category AS "카테고리",
    COUNT(*) AS "문제수",
    ROUND(AVG(correct_rate) * 100, 2) AS "평균_정답률(%)",
    SUM(total_solve_count) AS "총_풀이횟수",
    SUM(correct_solve_count) AS "총_정답횟수"
FROM question_stats_view 
GROUP BY category
ORDER BY AVG(correct_rate) DESC;

-- ================================================================================================
-- 7. 난이도별 평균 정답률 조회  
-- API: GET /api/question-stats/analytics/difficulty-average
-- ================================================================================================

-- 각 난이도별 평균 정답률 계산
SELECT 
    difficulty_level AS "난이도",
    COUNT(*) AS "문제수",
    ROUND(AVG(correct_rate) * 100, 2) AS "평균_정답률(%)",
    SUM(total_solve_count) AS "총_풀이횟수",
    SUM(correct_solve_count) AS "총_정답횟수"
FROM question_stats_view 
GROUP BY difficulty_level
ORDER BY 
    CASE difficulty_level 
        WHEN 'A' THEN 1 
        WHEN 'B' THEN 2 
        WHEN 'C' THEN 3 
    END;

-- ================================================================================================
-- 8. 문제 유형별 총 풀이 횟수 조회
-- API: GET /api/question-stats/analytics/type-total
-- ================================================================================================

-- 각 문제 유형별 총 풀이 횟수 및 평균 정답률 계산
SELECT 
    question_type AS "문제유형",
    COUNT(*) AS "문제수",
    SUM(total_solve_count) AS "총_풀이횟수",
    SUM(correct_solve_count) AS "총_정답횟수",
    ROUND(AVG(correct_rate) * 100, 2) AS "평균_정답률(%)",
    SUM(distinct_user_count) AS "총_참여사용자수"
FROM question_stats_view 
GROUP BY question_type
ORDER BY SUM(total_solve_count) DESC;

-- ================================================================================================
-- 9. 통계 요약 정보 조회
-- API: GET /api/question-stats/summary
-- ================================================================================================

-- 전체 통계 요약 정보
SELECT 
    COUNT(*) AS "총_문제수",
    SUM(total_solve_count) AS "전체_총_풀이횟수",
    SUM(correct_solve_count) AS "전체_총_정답횟수",
    ROUND(SUM(correct_solve_count) / SUM(total_solve_count) * 100, 2) AS "전체_평균_정답률(%)",
    ROUND(AVG(avg_solve_attempts_per_user), 2) AS "전체_평균_시도횟수",
    COUNT(DISTINCT distinct_user_count) AS "참여한_사용자_그룹수"
FROM question_stats_view;

-- 가장 많이 풀린 문제 조회
SELECT 
    '가장 많이 풀린 문제' AS "구분",
    question_id AS "문제ID",
    question_type AS "문제유형",
    category AS "카테고리",
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)"
FROM question_stats_view 
ORDER BY total_solve_count DESC 
LIMIT 1;

-- 가장 정답률이 높은 문제 조회
SELECT 
    '가장 정답률이 높은 문제' AS "구분",
    question_id AS "문제ID", 
    question_type AS "문제유형",
    category AS "카테고리",
    difficulty_level AS "난이도",
    total_solve_count AS "총_풀이횟수",
    ROUND(correct_rate * 100, 2) AS "정답률(%)"
FROM question_stats_view 
ORDER BY correct_rate DESC 
LIMIT 1;

-- ================================================================================================
-- 10. 원본 테이블 조인을 통한 상세 조회 (뷰를 사용하지 않는 방법)
-- ================================================================================================

-- 특정 문제(ID=1)에 대한 상세 분석 - 실제 문제 내용과 함께 통계 정보 조회
SELECT 
    q.id AS "문제ID",
    q.question_sentence AS "문제내용",
    q.question_type AS "문제유형",
    q.category AS "카테고리", 
    q.difficulty_level AS "난이도",
    COUNT(qa.id) AS "총_풀이횟수",
    SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) AS "총_정답횟수",
    ROUND(SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) / COUNT(qa.id) * 100, 2) AS "정답률(%)",
    ROUND(AVG(qa.solve_count), 2) AS "평균_시도횟수",
    COUNT(DISTINCT qa.user_id) AS "순_사용자수"
FROM question q
LEFT JOIN question_answer qa ON q.id = qa.question_id
WHERE q.id = 1
GROUP BY q.id, q.question_sentence, q.question_type, q.category, q.difficulty_level;

-- ================================================================================================
-- 사용자별 문제 풀이 현황 조회 (추가 분석)
-- ================================================================================================

-- 각 사용자별 풀이 현황 요약
SELECT 
    qa.user_id AS "사용자ID",
    COUNT(qa.id) AS "총_풀이횟수",
    SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) AS "총_정답횟수",
    ROUND(SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) / COUNT(qa.id) * 100, 2) AS "개인_정답률(%)",
    COUNT(DISTINCT qa.question_id) AS "푼_문제수",
    ROUND(AVG(qa.solve_count), 2) AS "평균_시도횟수"
FROM question_answer qa
GROUP BY qa.user_id
ORDER BY COUNT(qa.id) DESC;

-- ================================================================================================
-- 주의사항 및 참고 정보
-- ================================================================================================

/*
1. 이 스크립트의 쿼리들은 현재 db_scripts/data.sql에 있는 샘플 데이터를 기준으로 작성되었습니다.

2. 실제 운영 환경에서는 데이터 양이 많으므로 다음과 같은 최적화를 고려해야 합니다:
   - LIMIT과 OFFSET을 사용한 페이징
   - 적절한 인덱스 활용 (이미 schema.sql에 정의됨)
   - WHERE 조건을 통한 데이터 필터링

3. 정답률 계산 시 소수점 처리:
   - API는 BigDecimal을 사용하여 0.0~1.0 범위로 반환
   - 이 쿼리에서는 ROUND 함수를 사용하여 백분율(%)로 표시

4. 뷰(question_stats_view) 활용의 장점:
   - 복잡한 조인과 집계 연산을 단순화
   - 일관된 통계 계산 로직 보장
   - 성능 최적화 (뷰에 인덱스 활용 가능)

5. 각 쿼리는 독립적으로 실행 가능하며, 필요에 따라 WHERE 조건을 수정하여 사용할 수 있습니다.
*/
