package entity.view.sample.eng_learning.service;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.QuestionStatsView;
import entity.view.sample.eng_learning.repository.QuestionStatsViewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class QuestionStatsViewService {

    private final QuestionStatsViewRepository questionStatsViewRepository;

    public QuestionStatsViewService(QuestionStatsViewRepository questionStatsViewRepository) {
        this.questionStatsViewRepository = questionStatsViewRepository;
    }

    /**
     * 모든 문제 통계 조회
     */
    public List<QuestionStatsView> getAllQuestionStats() {
        return questionStatsViewRepository.findAll();
    }

    /**
     * 특정 문제의 통계 조회
     */
    public Optional<QuestionStatsView> getQuestionStatsById(Long questionId) {
        return questionStatsViewRepository.findById(questionId);
    }

    /**
     * 문제 유형별 통계 조회
     */
    public List<QuestionStatsView> getStatsByQuestionType(Question.QuestionType questionType) {
        return questionStatsViewRepository.findByQuestionType(questionType);
    }

    /**
     * 카테고리별 통계 조회
     */
    public List<QuestionStatsView> getStatsByCategory(Question.Category category) {
        return questionStatsViewRepository.findByCategory(category);
    }

    /**
     * 난이도별 통계 조회
     */
    public List<QuestionStatsView> getStatsByDifficultyLevel(Question.DifficultyLevel difficultyLevel) {
        return questionStatsViewRepository.findByDifficultyLevel(difficultyLevel);
    }

    /**
     * 정답률 범위로 통계 조회
     */
    public List<QuestionStatsView> getStatsByCorrectRateRange(BigDecimal minRate, BigDecimal maxRate) {
        return questionStatsViewRepository.findByCorrectRateBetween(minRate, maxRate);
    }

    /**
     * 인기 문제 조회 (총 풀이 횟수 기준)
     */
    public List<QuestionStatsView> getPopularQuestions(Long minSolveCount) {
        return questionStatsViewRepository.findByTotalSolveCountGreaterThanEqual(minSolveCount);
    }

    /**
     * 문제 유형과 카테고리로 필터링된 통계 조회
     */
    public List<QuestionStatsView> getStatsByTypeAndCategory(Question.QuestionType questionType, Question.Category category) {
        return questionStatsViewRepository.findByQuestionTypeAndCategory(questionType, category);
    }

    /**
     * 정답률 순으로 정렬된 통계 조회 (페이징)
     */
    public Page<QuestionStatsView> getStatsOrderByCorrectRate(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return questionStatsViewRepository.findAllByOrderByCorrectRateDesc(pageable);
    }

    /**
     * 총 풀이 횟수 순으로 정렬된 통계 조회 (페이징)
     */
    public Page<QuestionStatsView> getStatsOrderByTotalSolveCount(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return questionStatsViewRepository.findAllByOrderByTotalSolveCountDesc(pageable);
    }

    /**
     * 어려운 문제 분석 (정답률이 낮고 풀이 횟수가 많은 문제)
     */
    public List<QuestionStatsView> getDifficultQuestions(Double maxCorrectRate, Long minSolveCount) {
        BigDecimal maxRate = BigDecimal.valueOf(maxCorrectRate);
        return questionStatsViewRepository.findDifficultQuestions(maxRate, minSolveCount);
    }

    /**
     * 카테고리별 평균 정답률 조회
     */
    public Map<Question.Category, BigDecimal> getAverageCorrectRateByCategory() {
        List<Object[]> results = questionStatsViewRepository.findAverageCorrectRateByCategory();
        Map<Question.Category, BigDecimal> categoryStats = new HashMap<>();
        
        for (Object[] result : results) {
            Question.Category category = (Question.Category) result[0];
            BigDecimal avgCorrectRate = (BigDecimal) result[1];
            categoryStats.put(category, avgCorrectRate);
        }
        
        return categoryStats;
    }

    /**
     * 난이도별 평균 정답률 조회
     */
    public Map<Question.DifficultyLevel, BigDecimal> getAverageCorrectRateByDifficultyLevel() {
        List<Object[]> results = questionStatsViewRepository.findAverageCorrectRateByDifficultyLevel();
        Map<Question.DifficultyLevel, BigDecimal> difficultyStats = new HashMap<>();
        
        for (Object[] result : results) {
            Question.DifficultyLevel difficulty = (Question.DifficultyLevel) result[0];
            BigDecimal avgCorrectRate = (BigDecimal) result[1];
            difficultyStats.put(difficulty, avgCorrectRate);
        }
        
        return difficultyStats;
    }

    /**
     * 문제 유형별 총 풀이 횟수 조회
     */
    public Map<Question.QuestionType, Long> getTotalSolveCountByQuestionType() {
        List<Object[]> results = questionStatsViewRepository.findTotalSolveCountByQuestionType();
        Map<Question.QuestionType, Long> typeStats = new HashMap<>();
        
        for (Object[] result : results) {
            Question.QuestionType questionType = (Question.QuestionType) result[0];
            Long totalSolveCount = (Long) result[1];
            typeStats.put(questionType, totalSolveCount);
        }
        
        return typeStats;
    }

    /**
     * 통계 요약 정보 조회
     */
    public Map<String, Object> getStatsSummary() {
        List<QuestionStatsView> allStats = questionStatsViewRepository.findAll();
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalQuestions", allStats.size());
        
        if (!allStats.isEmpty()) {
            // 전체 평균 정답률 계산
            BigDecimal totalCorrectRate = allStats.stream()
                    .map(QuestionStatsView::getCorrectRate)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal avgCorrectRate = totalCorrectRate.divide(BigDecimal.valueOf(allStats.size()), 4, java.math.RoundingMode.HALF_UP);
            summary.put("averageCorrectRate", avgCorrectRate);
            
            // 전체 총 풀이 횟수 계산
            Long totalSolveCount = allStats.stream()
                    .mapToLong(QuestionStatsView::getTotalSolveCount)
                    .sum();
            summary.put("totalSolveCount", totalSolveCount);
            
            // 전체 총 정답 횟수 계산
            Long totalCorrectCount = allStats.stream()
                    .mapToLong(QuestionStatsView::getCorrectSolveCount)
                    .sum();
            summary.put("totalCorrectCount", totalCorrectCount);
            
            // 가장 많이 풀린 문제
            QuestionStatsView mostSolvedQuestion = allStats.stream()
                    .max((q1, q2) -> q1.getTotalSolveCount().compareTo(q2.getTotalSolveCount()))
                    .orElse(null);
            summary.put("mostSolvedQuestion", mostSolvedQuestion);
            
            // 가장 정답률이 높은 문제
            QuestionStatsView highestCorrectRateQuestion = allStats.stream()
                    .max((q1, q2) -> q1.getCorrectRate().compareTo(q2.getCorrectRate()))
                    .orElse(null);
            summary.put("highestCorrectRateQuestion", highestCorrectRateQuestion);
        }
        
        return summary;
    }
}
