-- Question 테이블 생성 DDL (컬럼 코멘트 포함)
CREATE TABLE IF NOT EXISTS question (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '문제 고유 ID',
    question_type VARCHAR(50) NOT NULL COMMENT '문제 유형 (빈칸 추론, 동의어 찾기, 주관식 문제)',
    category VARCHAR(50) NOT NULL COMMENT '카테고리 (여행, 비즈니스, 일상, 학습)',
    difficulty_level VARCHAR(10) NOT NULL COMMENT '난이도 (A-B-C)',
    question_sentence VARCHAR(1000) NOT NULL COMMENT '문제 문장 (빈칸 표시, 밑줄 표시, 표시 없음, ex- "I am very __________!", "I am very _powerful_!", "I have 3 legs and 4 arms, who am I?")',
    answer_options VARCHAR(500) COMMENT '선택지 정답 (빈칸 정답, 동의어 정답, 정답 없음)',
    answer_written VARCHAR(500) COMMENT '주관식 정답',
    explanation VARCHAR(1000) COMMENT '문제 해설'
) COMMENT '영어 학습 문제 테이블';

-- QuestionAnswer 테이블 생성 DDL (컬럼 코멘트 포함)
CREATE TABLE IF NOT EXISTS question_answer (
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

-- 인덱스 생성
CREATE INDEX idx_question_type ON question(question_type);
CREATE INDEX idx_question_category ON question(category);
CREATE INDEX idx_question_difficulty ON question(difficulty_level);
CREATE INDEX idx_question_type_category ON question(question_type, category);
CREATE INDEX idx_question_category_difficulty ON question(category, difficulty_level);

CREATE INDEX idx_answer_user_id ON question_answer(user_id);
CREATE INDEX idx_answer_question_id ON question_answer(question_id);
CREATE INDEX idx_answer_session_type ON question_answer(session_type);
CREATE INDEX idx_answer_timestamp ON question_answer(timestamp);
CREATE INDEX idx_answer_user_question ON question_answer(user_id, question_id);
CREATE INDEX idx_answer_user_session ON question_answer(user_id, session_type);
CREATE INDEX idx_answer_correctness ON question_answer(is_correct);

-- 영어 학습 앱의 문제별 통계 정보를 담는 뷰
CREATE OR REPLACE VIEW question_stats_view AS
SELECT
    qa.question_id AS question_id,
    q.question_type AS question_type,
    q.category AS category,
    q.difficulty_level AS difficulty_level,
    COUNT(*) AS total_solve_count,
    SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) AS correct_solve_count,
    SUM(CASE WHEN qa.is_correct = TRUE THEN 1 ELSE 0 END) / COUNT(*) AS correct_rate,
    AVG(qa.solve_count) AS avg_solve_attempts_per_user,
    COUNT(DISTINCT qa.user_id) AS distinct_user_count
FROM
    question_answer qa
JOIN
    question q ON qa.question_id = q.id
GROUP BY
    qa.question_id,
    q.question_type,
    q.category,
    q.difficulty_level;
