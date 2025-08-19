package entity.view.sample.eng_learning.repository;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.QuestionStatsView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface QuestionStatsViewRepository extends JpaRepository<QuestionStatsView, Long> {

    /**
     * 문제 유형별 통계 조회
     */
    List<QuestionStatsView> findByQuestionType(Question.QuestionType questionType);

    /**
     * 카테고리별 통계 조회
     */
    List<QuestionStatsView> findByCategory(Question.Category category);

    /**
     * 난이도별 통계 조회
     */
    List<QuestionStatsView> findByDifficultyLevel(Question.DifficultyLevel difficultyLevel);

    /**
     * 정답률 범위로 통계 조회
     */
    List<QuestionStatsView> findByCorrectRateBetween(BigDecimal minRate, BigDecimal maxRate);

    /**
     * 총 풀이 횟수가 특정 값 이상인 문제들의 통계 조회
     */
    List<QuestionStatsView> findByTotalSolveCountGreaterThanEqual(Long minSolveCount);

    /**
     * 문제 유형과 카테고리로 필터링된 통계 조회
     */
    List<QuestionStatsView> findByQuestionTypeAndCategory(Question.QuestionType questionType, Question.Category category);

    /**
     * 정답률 순으로 정렬된 통계 조회 (페이징 지원)
     */
    Page<QuestionStatsView> findAllByOrderByCorrectRateDesc(Pageable pageable);

    /**
     * 총 풀이 횟수 순으로 정렬된 통계 조회 (페이징 지원)
     */
    Page<QuestionStatsView> findAllByOrderByTotalSolveCountDesc(Pageable pageable);

    /**
     * 정답률이 특정 값 이하이고 총 풀이 횟수가 특정 값 이상인 문제들 조회 (어려운 문제 분석용)
     */
    @Query("SELECT qsv FROM QuestionStatsView qsv WHERE qsv.correctRate <= :maxCorrectRate AND qsv.totalSolveCount >= :minSolveCount ORDER BY qsv.correctRate ASC")
    List<QuestionStatsView> findDifficultQuestions(@Param("maxCorrectRate") BigDecimal maxCorrectRate, 
                                                  @Param("minSolveCount") Long minSolveCount);

    /**
     * 카테고리별 평균 정답률 조회
     */
    @Query("SELECT qsv.category, AVG(qsv.correctRate) FROM QuestionStatsView qsv GROUP BY qsv.category")
    List<Object[]> findAverageCorrectRateByCategory();

    /**
     * 난이도별 평균 정답률 조회
     */
    @Query("SELECT qsv.difficultyLevel, AVG(qsv.correctRate) FROM QuestionStatsView qsv GROUP BY qsv.difficultyLevel")
    List<Object[]> findAverageCorrectRateByDifficultyLevel();

    /**
     * 문제 유형별 총 풀이 횟수 합계 조회
     */
    @Query("SELECT qsv.questionType, SUM(qsv.totalSolveCount) FROM QuestionStatsView qsv GROUP BY qsv.questionType")
    List<Object[]> findTotalSolveCountByQuestionType();
}
