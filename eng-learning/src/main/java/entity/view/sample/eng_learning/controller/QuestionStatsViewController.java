package entity.view.sample.eng_learning.controller;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.QuestionStatsView;
import entity.view.sample.eng_learning.service.QuestionStatsViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/question-stats")
@CrossOrigin(origins = "*")
public class QuestionStatsViewController {

    private final QuestionStatsViewService questionStatsViewService;

    public QuestionStatsViewController(QuestionStatsViewService questionStatsViewService) {
        this.questionStatsViewService = questionStatsViewService;
    }

    /**
     * 모든 문제 통계 조회
     * GET /api/question-stats
     */
    @GetMapping
    public ResponseEntity<List<QuestionStatsView>> getAllQuestionStats() {
        List<QuestionStatsView> stats = questionStatsViewService.getAllQuestionStats();
        return ResponseEntity.ok(stats);
    }

    /**
     * 특정 문제의 통계 조회
     * GET /api/question-stats/{questionId}
     */
    @GetMapping("/{questionId}")
    public ResponseEntity<QuestionStatsView> getQuestionStatsById(@PathVariable Long questionId) {
        Optional<QuestionStatsView> stats = questionStatsViewService.getQuestionStatsById(questionId);
        return stats.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 문제 유형별 통계 조회
     * GET /api/question-stats/by-type/{questionType}
     */
    @GetMapping("/by-type/{questionType}")
    public ResponseEntity<List<QuestionStatsView>> getStatsByQuestionType(@PathVariable String questionType) {
        try {
            Question.QuestionType type = Question.QuestionType.valueOf(questionType.toUpperCase());
            List<QuestionStatsView> stats = questionStatsViewService.getStatsByQuestionType(type);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 카테고리별 통계 조회
     * GET /api/question-stats/by-category/{category}
     */
    @GetMapping("/by-category/{category}")
    public ResponseEntity<List<QuestionStatsView>> getStatsByCategory(@PathVariable String category) {
        try {
            Question.Category cat = Question.Category.valueOf(category.toUpperCase());
            List<QuestionStatsView> stats = questionStatsViewService.getStatsByCategory(cat);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 난이도별 통계 조회
     * GET /api/question-stats/by-difficulty/{difficultyLevel}
     */
    @GetMapping("/by-difficulty/{difficultyLevel}")
    public ResponseEntity<List<QuestionStatsView>> getStatsByDifficultyLevel(@PathVariable String difficultyLevel) {
        try {
            Question.DifficultyLevel difficulty = Question.DifficultyLevel.valueOf(difficultyLevel.toUpperCase());
            List<QuestionStatsView> stats = questionStatsViewService.getStatsByDifficultyLevel(difficulty);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 정답률 범위로 통계 조회
     * GET /api/question-stats/by-correct-rate?minRate={minRate}&maxRate={maxRate}
     */
    @GetMapping("/by-correct-rate")
    public ResponseEntity<List<QuestionStatsView>> getStatsByCorrectRateRange(
            @RequestParam Double minRate,
            @RequestParam Double maxRate) {
        if (minRate < 0 || maxRate > 1 || minRate > maxRate) {
            return ResponseEntity.badRequest().build();
        }
        
        BigDecimal min = BigDecimal.valueOf(minRate);
        BigDecimal max = BigDecimal.valueOf(maxRate);
        List<QuestionStatsView> stats = questionStatsViewService.getStatsByCorrectRateRange(min, max);
        return ResponseEntity.ok(stats);
    }

    /**
     * 인기 문제 조회 (총 풀이 횟수 기준)
     * GET /api/question-stats/popular?minSolveCount={minSolveCount}
     */
    @GetMapping("/popular")
    public ResponseEntity<List<QuestionStatsView>> getPopularQuestions(
            @RequestParam(defaultValue = "10") Long minSolveCount) {
        List<QuestionStatsView> stats = questionStatsViewService.getPopularQuestions(minSolveCount);
        return ResponseEntity.ok(stats);
    }

    /**
     * 문제 유형과 카테고리로 필터링된 통계 조회
     * GET /api/question-stats/filter?questionType={type}&category={category}
     */
    @GetMapping("/filter")
    public ResponseEntity<List<QuestionStatsView>> getStatsByTypeAndCategory(
            @RequestParam String questionType,
            @RequestParam String category) {
        try {
            Question.QuestionType type = Question.QuestionType.valueOf(questionType.toUpperCase());
            Question.Category cat = Question.Category.valueOf(category.toUpperCase());
            List<QuestionStatsView> stats = questionStatsViewService.getStatsByTypeAndCategory(type, cat);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * 정답률 순으로 정렬된 통계 조회 (페이징)
     * GET /api/question-stats/sorted/correct-rate?page={page}&size={size}
     */
    @GetMapping("/sorted/correct-rate")
    public ResponseEntity<Page<QuestionStatsView>> getStatsOrderByCorrectRate(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<QuestionStatsView> stats = questionStatsViewService.getStatsOrderByCorrectRate(page, size);
        return ResponseEntity.ok(stats);
    }

    /**
     * 총 풀이 횟수 순으로 정렬된 통계 조회 (페이징)
     * GET /api/question-stats/sorted/solve-count?page={page}&size={size}
     */
    @GetMapping("/sorted/solve-count")
    public ResponseEntity<Page<QuestionStatsView>> getStatsOrderByTotalSolveCount(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<QuestionStatsView> stats = questionStatsViewService.getStatsOrderByTotalSolveCount(page, size);
        return ResponseEntity.ok(stats);
    }

    /**
     * 어려운 문제 분석 (정답률이 낮고 풀이 횟수가 많은 문제)
     * GET /api/question-stats/difficult?maxCorrectRate={rate}&minSolveCount={count}
     */
    @GetMapping("/difficult")
    public ResponseEntity<List<QuestionStatsView>> getDifficultQuestions(
            @RequestParam(defaultValue = "0.5") Double maxCorrectRate,
            @RequestParam(defaultValue = "5") Long minSolveCount) {
        if (maxCorrectRate < 0 || maxCorrectRate > 1) {
            return ResponseEntity.badRequest().build();
        }
        
        List<QuestionStatsView> stats = questionStatsViewService.getDifficultQuestions(maxCorrectRate, minSolveCount);
        return ResponseEntity.ok(stats);
    }

    /**
     * 카테고리별 평균 정답률 조회
     * GET /api/question-stats/analytics/category-average
     */
    @GetMapping("/analytics/category-average")
    public ResponseEntity<Map<Question.Category, BigDecimal>> getAverageCorrectRateByCategory() {
        Map<Question.Category, BigDecimal> categoryStats = questionStatsViewService.getAverageCorrectRateByCategory();
        return ResponseEntity.ok(categoryStats);
    }

    /**
     * 난이도별 평균 정답률 조회
     * GET /api/question-stats/analytics/difficulty-average
     */
    @GetMapping("/analytics/difficulty-average")
    public ResponseEntity<Map<Question.DifficultyLevel, BigDecimal>> getAverageCorrectRateByDifficultyLevel() {
        Map<Question.DifficultyLevel, BigDecimal> difficultyStats = questionStatsViewService.getAverageCorrectRateByDifficultyLevel();
        return ResponseEntity.ok(difficultyStats);
    }

    /**
     * 문제 유형별 총 풀이 횟수 조회
     * GET /api/question-stats/analytics/type-total
     */
    @GetMapping("/analytics/type-total")
    public ResponseEntity<Map<Question.QuestionType, Long>> getTotalSolveCountByQuestionType() {
        Map<Question.QuestionType, Long> typeStats = questionStatsViewService.getTotalSolveCountByQuestionType();
        return ResponseEntity.ok(typeStats);
    }

    /**
     * 통계 요약 정보 조회
     * GET /api/question-stats/summary
     */
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getStatsSummary() {
        Map<String, Object> summary = questionStatsViewService.getStatsSummary();
        return ResponseEntity.ok(summary);
    }

    /**
     * 사용 가능한 문제 유형 목록 조회
     * GET /api/question-stats/enums/question-types
     */
    @GetMapping("/enums/question-types")
    public ResponseEntity<Question.QuestionType[]> getQuestionTypes() {
        return ResponseEntity.ok(Question.QuestionType.values());
    }

    /**
     * 사용 가능한 카테고리 목록 조회
     * GET /api/question-stats/enums/categories
     */
    @GetMapping("/enums/categories")
    public ResponseEntity<Question.Category[]> getCategories() {
        return ResponseEntity.ok(Question.Category.values());
    }

    /**
     * 사용 가능한 난이도 목록 조회
     * GET /api/question-stats/enums/difficulty-levels
     */
    @GetMapping("/enums/difficulty-levels")
    public ResponseEntity<Question.DifficultyLevel[]> getDifficultyLevels() {
        return ResponseEntity.ok(Question.DifficultyLevel.values());
    }
}
