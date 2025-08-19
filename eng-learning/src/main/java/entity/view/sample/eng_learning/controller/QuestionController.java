package entity.view.sample.eng_learning.controller;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.Question.QuestionType;
import entity.view.sample.eng_learning.entity.Question.Category;
import entity.view.sample.eng_learning.entity.Question.DifficultyLevel;
import entity.view.sample.eng_learning.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // 모든 문제 조회
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    // ID로 문제 조회
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        Optional<Question> question = questionService.getQuestionById(id);
        return question.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // 문제 유형별 조회
    @GetMapping("/type/{questionType}")
    public ResponseEntity<List<Question>> getQuestionsByType(@PathVariable QuestionType questionType) {
        List<Question> questions = questionService.getQuestionsByType(questionType);
        return ResponseEntity.ok(questions);
    }

    // 카테고리별 조회
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable Category category) {
        List<Question> questions = questionService.getQuestionsByCategory(category);
        return ResponseEntity.ok(questions);
    }

    // 난이도별 조회
    @GetMapping("/difficulty/{difficultyLevel}")
    public ResponseEntity<List<Question>> getQuestionsByDifficulty(@PathVariable DifficultyLevel difficultyLevel) {
        List<Question> questions = questionService.getQuestionsByDifficulty(difficultyLevel);
        return ResponseEntity.ok(questions);
    }

    // 문제 유형 + 카테고리별 조회
    @GetMapping("/type/{questionType}/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByTypeAndCategory(
            @PathVariable QuestionType questionType, 
            @PathVariable Category category) {
        List<Question> questions = questionService.getQuestionsByTypeAndCategory(questionType, category);
        return ResponseEntity.ok(questions);
    }

    // 문제 유형 + 난이도별 조회
    @GetMapping("/type/{questionType}/difficulty/{difficultyLevel}")
    public ResponseEntity<List<Question>> getQuestionsByTypeAndDifficulty(
            @PathVariable QuestionType questionType, 
            @PathVariable DifficultyLevel difficultyLevel) {
        List<Question> questions = questionService.getQuestionsByTypeAndDifficulty(questionType, difficultyLevel);
        return ResponseEntity.ok(questions);
    }

    // 카테고리 + 난이도별 조회
    @GetMapping("/category/{category}/difficulty/{difficultyLevel}")
    public ResponseEntity<List<Question>> getQuestionsByCategoryAndDifficulty(
            @PathVariable Category category, 
            @PathVariable DifficultyLevel difficultyLevel) {
        List<Question> questions = questionService.getQuestionsByCategoryAndDifficulty(category, difficultyLevel);
        return ResponseEntity.ok(questions);
    }

    // 문제 유형 + 카테고리 + 난이도별 조회
    @GetMapping("/type/{questionType}/category/{category}/difficulty/{difficultyLevel}")
    public ResponseEntity<List<Question>> getQuestionsByTypeAndCategoryAndDifficulty(
            @PathVariable QuestionType questionType,
            @PathVariable Category category, 
            @PathVariable DifficultyLevel difficultyLevel) {
        List<Question> questions = questionService.getQuestionsByTypeAndCategoryAndDifficulty(
                questionType, category, difficultyLevel);
        return ResponseEntity.ok(questions);
    }

    // 문제 문장 키워드 검색
    @GetMapping("/search")
    public ResponseEntity<List<Question>> searchQuestionsByKeyword(@RequestParam String keyword) {
        List<Question> questions = questionService.searchQuestionsByKeyword(keyword);
        return ResponseEntity.ok(questions);
    }

    // 랜덤 문제 조회
    @GetMapping("/random")
    public ResponseEntity<List<Question>> getRandomQuestions(@RequestParam(defaultValue = "5") int limit) {
        List<Question> questions = questionService.getRandomQuestions(limit);
        return ResponseEntity.ok(questions);
    }

    // 특정 조건의 랜덤 문제 조회
    @GetMapping("/random/category/{category}/difficulty/{difficultyLevel}")
    public ResponseEntity<List<Question>> getRandomQuestionsByCategoryAndDifficulty(
            @PathVariable Category category,
            @PathVariable DifficultyLevel difficultyLevel,
            @RequestParam(defaultValue = "5") int limit) {
        List<Question> questions = questionService.getRandomQuestionsByCategoryAndDifficulty(
                category, difficultyLevel, limit);
        return ResponseEntity.ok(questions);
    }

    // 문제 저장
    @PostMapping
    public ResponseEntity<Question> createQuestion(@RequestBody Question question) {
        try {
            Question savedQuestion = questionService.saveQuestion(question);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedQuestion);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // 문제 업데이트
    @PutMapping("/{id}")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id, 
            @RequestBody Question question) {
        try {
            Question updatedQuestion = questionService.updateQuestion(id, question);
            return ResponseEntity.ok(updatedQuestion);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // 문제 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        try {
            questionService.deleteQuestion(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 통계 - 문제 유형별 개수
    @GetMapping("/stats/by-type")
    public ResponseEntity<List<Object[]>> getQuestionCountByType() {
        List<Object[]> stats = questionService.getQuestionCountByType();
        return ResponseEntity.ok(stats);
    }

    // 통계 - 카테고리별 개수
    @GetMapping("/stats/by-category")
    public ResponseEntity<List<Object[]>> getQuestionCountByCategory() {
        List<Object[]> stats = questionService.getQuestionCountByCategory();
        return ResponseEntity.ok(stats);
    }

    // 통계 - 난이도별 개수
    @GetMapping("/stats/by-difficulty")
    public ResponseEntity<List<Object[]>> getQuestionCountByDifficulty() {
        List<Object[]> stats = questionService.getQuestionCountByDifficulty();
        return ResponseEntity.ok(stats);
    }

    // 특정 카테고리의 특정 난이도 문제 개수
    @GetMapping("/stats/category/{category}/difficulty/{difficultyLevel}/count")
    public ResponseEntity<Long> getQuestionCountByCategoryAndDifficulty(
            @PathVariable Category category, 
            @PathVariable DifficultyLevel difficultyLevel) {
        Long count = questionService.getQuestionCountByCategoryAndDifficulty(category, difficultyLevel);
        return ResponseEntity.ok(count);
    }

    // 전체 문제 개수
    @GetMapping("/stats/total-count")
    public ResponseEntity<Long> getTotalQuestionCount() {
        long count = questionService.getTotalQuestionCount();
        return ResponseEntity.ok(count);
    }
}
