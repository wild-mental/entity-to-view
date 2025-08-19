-- Question과 QuestionAnswer 테이블에 데이터가 없을 때만 초기 더미 데이터 삽입
-- Spring Boot는 data.sql을 자동으로 실행합니다.

-- Question 테이블에 샘플 데이터 삽입
INSERT INTO question (question_type, category, difficulty_level, question_sentence, answer_options, answer_written, explanation)
SELECT * FROM (
    SELECT 'FILL_IN_BLANK' as question_type, 'LEARNING' as category, 'A' as difficulty_level, 'The capital of Korea is ______.' as question_sentence, 'Seoul,Busan,Incheon,Daegu' as answer_options, 'Seoul' as answer_written, 'The capital city of South Korea is Seoul.' as explanation
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'LEARNING', 'A', 'The capital of France is ______.', 'Paris,Lyon,Marseille,Nice', 'Paris', 'Paris is the capital and most populous city of France.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'LEARNING', 'B', 'Find a synonym for "powerful": strong, weak, small, quiet', 'strong', 'strong', 'Powerful and strong have similar meanings.'
    UNION ALL
    SELECT 'SUBJECTIVE', 'LEARNING', 'B', 'Describe the relationship between the Earth and the Sun.', NULL, 'The Earth revolves around the Sun', 'The Earth orbits the Sun in an elliptical path, taking approximately 365.25 days to complete one orbit.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'LEARNING', 'A', 'Water boils at ______ degrees Celsius.', '100,90,110,120', '100', 'At standard atmospheric pressure, water boils at 100 degrees Celsius.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'LEARNING', 'C', 'The moon is made of ______. This is a myth.', 'cheese,rock,metal,gas', 'rock', 'The moon is primarily composed of rock and metal, not cheese as in the old myth.'
    UNION ALL
    SELECT 'SUBJECTIVE', 'LEARNING', 'B', 'Who wrote Romeo and Juliet?', NULL, 'William Shakespeare', 'Romeo and Juliet is a tragedy written by William Shakespeare early in his career.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'LEARNING', 'B', 'Einstein developed the theory of ______.', 'relativity,gravity,evolution,quantum', 'relativity', 'Albert Einstein is famous for his theory of relativity.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'TRAVEL', 'A', 'The ______ is the largest ocean.', 'Pacific,Atlantic,Indian,Arctic', 'Pacific', 'The Pacific Ocean is the largest ocean on Earth.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'BUSINESS', 'A', '______ is a programming language.', 'Python,Word,Excel,Photoshop', 'Python', 'Python is a high-level programming language.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'BUSINESS', 'B', 'HTML stands for HyperText Markup ______.', 'Language,Link,Level,Logic', 'Language', 'HTML stands for HyperText Markup Language.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'BUSINESS', 'B', '______ is an object-oriented language.', 'Java,HTML,CSS,SQL', 'Java', 'Java is a popular object-oriented programming language.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'TRAVEL', 'C', 'The Great Wall of China is visible from space. True or False?', 'False,True', 'False', 'Contrary to popular belief, the Great Wall of China is not visible from space with the naked eye.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'TRAVEL', 'A', 'Mount ______ is the highest mountain.', 'Everest,Fuji,Kilimanjaro,McKinley', 'Everest', 'Mount Everest is the highest mountain peak in the world.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'TRAVEL', 'B', 'The ______ is the longest river.', 'Nile,Amazon,Mississippi,Yangtze', 'Nile', 'The Nile River is traditionally considered the longest river in the world.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'DAILY_LIFE', 'A', '______ occurs in plants.', 'Photosynthesis,Respiration,Digestion,Circulation', 'Photosynthesis', 'Photosynthesis is the process by which plants convert light energy into chemical energy.'
    UNION ALL
    SELECT 'SYNONYM_FINDING', 'DAILY_LIFE', 'B', 'Humans have ______ pairs of chromosomes.', '23,24,22,25', '23', 'Humans typically have 23 pairs of chromosomes, for a total of 46 chromosomes.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'DAILY_LIFE', 'A', 'DNA stands for Deoxyribonucleic ______.', 'Acid,Base,Compound,Element', 'Acid', 'DNA stands for Deoxyribonucleic Acid.'
    UNION ALL
    SELECT 'FILL_IN_BLANK', 'LEARNING', 'B', 'The speed of light is approximately ______ km/s.', '300000,250000,350000,400000', '300000', 'The speed of light in a vacuum is approximately 299,792,458 meters per second or about 300,000 km/s.'
    UNION ALL
    SELECT 'SUBJECTIVE', 'LEARNING', 'B', 'Who discovered gravity?', NULL, 'Isaac Newton', 'Sir Isaac Newton is credited with discovering the law of universal gravitation.'
) AS tmp
WHERE NOT EXISTS (
    SELECT 1 FROM question LIMIT 1
);

-- QuestionAnswer 테이블에 데이터가 없을 때만 삽입
INSERT INTO question_answer (user_id, question_id, timestamp, session_type, solve_count, answer_submitted, is_correct)
SELECT * FROM (
    SELECT 1 as user_id, 1 as question_id, '2024-01-15 09:00:00' as timestamp, 'MAIN' as session_type, 1 as solve_count, 'The capital of Korea is Seoul.' as answer_submitted, true as is_correct
    UNION ALL
    SELECT 1, 2, '2024-01-15 09:15:00', 'MAIN', 1, 'Paris is the capital of France.', true
    UNION ALL
    SELECT 1, 3, '2024-01-15 09:30:00', 'REPEAT', 2, 'strong', false
    UNION ALL
    SELECT 2, 4, '2024-01-15 10:00:00', 'MAIN', 1, 'The Earth revolves around the Sun.', true
    UNION ALL
    SELECT 2, 5, '2024-01-15 10:15:00', 'MAIN', 1, 'Water boils at 100 degrees Celsius.', true
    UNION ALL
    SELECT 2, 6, '2024-01-15 10:30:00', 'INCORRECT', 3, 'The moon is made of cheese.', false
    UNION ALL
    SELECT 3, 7, '2024-01-15 11:00:00', 'MAIN', 1, 'Shakespeare wrote Romeo and Juliet.', true
    UNION ALL
    SELECT 3, 8, '2024-01-15 11:15:00', 'REPEAT', 2, 'Einstein developed the theory of relativity.', true
    UNION ALL
    SELECT 3, 9, '2024-01-15 11:30:00', 'MAIN', 1, 'The Pacific is the largest ocean.', true
    UNION ALL
    SELECT 4, 10, '2024-01-15 12:00:00', 'MAIN', 1, 'Python is a programming language.', true
    UNION ALL
    SELECT 4, 11, '2024-01-15 12:15:00', 'INCORRECT', 2, 'HTML stands for Hyperlink Text Markup Language.', false
    UNION ALL
    SELECT 4, 12, '2024-01-15 12:30:00', 'REPEAT', 3, 'Java is an object-oriented language.', true
    UNION ALL
    SELECT 5, 13, '2024-01-15 13:00:00', 'MAIN', 1, 'The Great Wall of China is visible from space.', false
    UNION ALL
    SELECT 5, 14, '2024-01-15 13:15:00', 'MAIN', 1, 'Mount Everest is the highest mountain.', true
    UNION ALL
    SELECT 5, 15, '2024-01-15 13:30:00', 'REPEAT', 2, 'The Amazon is the longest river.', false
    UNION ALL
    SELECT 6, 16, '2024-01-15 14:00:00', 'MAIN', 1, 'Photosynthesis occurs in plants.', true
    UNION ALL
    SELECT 6, 17, '2024-01-15 14:15:00', 'INCORRECT', 2, 'Humans have 24 pairs of chromosomes.', false
    UNION ALL
    SELECT 6, 18, '2024-01-15 14:30:00', 'MAIN', 1, 'DNA stands for Deoxyribonucleic Acid.', true
    UNION ALL
    SELECT 7, 19, '2024-01-15 15:00:00', 'MAIN', 1, 'The speed of light is approximately 300,000 km/s.', true
    UNION ALL
    SELECT 7, 20, '2024-01-15 15:15:00', 'REPEAT', 2, 'Gravity was discovered by Isaac Newton.', true
) AS tmp
WHERE NOT EXISTS (
    SELECT 1 FROM question_answer LIMIT 1
);
