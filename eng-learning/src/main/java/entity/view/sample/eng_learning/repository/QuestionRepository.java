package entity.view.sample.eng_learning.repository;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.Question.QuestionType;
import entity.view.sample.eng_learning.entity.Question.Category;
import entity.view.sample.eng_learning.entity.Question.DifficultyLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // 문제 유형별 조회
    List<Question> findByQuestionType(QuestionType questionType);

    // 카테고리별 조회
    List<Question> findByCategory(Category category);

    // 난이도별 조회
    List<Question> findByDifficultyLevel(DifficultyLevel difficultyLevel);

    // 문제 유형 + 카테고리별 조회
    List<Question> findByQuestionTypeAndCategory(QuestionType questionType, Category category);

    // 문제 유형 + 난이도별 조회
    List<Question> findByQuestionTypeAndDifficultyLevel(QuestionType questionType, DifficultyLevel difficultyLevel);

    // 카테고리 + 난이도별 조회
    List<Question> findByCategoryAndDifficultyLevel(Category category, DifficultyLevel difficultyLevel);

    // 문제 유형 + 카테고리 + 난이도별 조회
    List<Question> findByQuestionTypeAndCategoryAndDifficultyLevel(
            QuestionType questionType, Category category, DifficultyLevel difficultyLevel);

    // 문제 문장에서 특정 키워드 검색
    List<Question> findByQuestionSentenceContaining(String keyword);

    // 문제 유형별 개수 조회
    @Query("SELECT q.questionType, COUNT(q) FROM Question q GROUP BY q.questionType")
    List<Object[]> countByQuestionType();

    // 카테고리별 개수 조회
    @Query("SELECT q.category, COUNT(q) FROM Question q GROUP BY q.category")
    List<Object[]> countByCategory();

    // 난이도별 개수 조회
    @Query("SELECT q.difficultyLevel, COUNT(q) FROM Question q GROUP BY q.difficultyLevel")
    List<Object[]> countByDifficultyLevel();

    // 특정 카테고리의 특정 난이도 문제 개수
    Long countByCategoryAndDifficultyLevel(Category category, DifficultyLevel difficultyLevel);

    // 랜덤 문제 조회 (특정 개수)
    @Query(value = "SELECT * FROM question ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Question> findRandomQuestions(@Param("limit") int limit);

    // 특정 조건의 랜덤 문제 조회
    @Query(value = "SELECT * FROM question WHERE category = :category AND difficulty_level = :difficultyLevel ORDER BY RAND() LIMIT :limit", nativeQuery = true)
    List<Question> findRandomQuestionsByCategoryAndDifficulty(
            @Param("category") String category, 
            @Param("difficultyLevel") String difficultyLevel, 
            @Param("limit") int limit);
}
