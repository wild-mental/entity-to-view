package entity.view.sample.eng_learning.controller;

import entity.view.sample.eng_learning.entity.QuestionAnswer;
import entity.view.sample.eng_learning.entity.QuestionAnswer.SessionType;
import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.service.QuestionAnswerService;
import entity.view.sample.eng_learning.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/question-answers")
public class QuestionAnswerController {

    private final QuestionAnswerService questionAnswerService;
    private final QuestionService questionService;

    @Autowired
    public QuestionAnswerController(QuestionAnswerService questionAnswerService, QuestionService questionService) {
        this.questionAnswerService = questionAnswerService;
        this.questionService = questionService;
    }

    // 모든 답변 조회
    @GetMapping
    public ResponseEntity<List<QuestionAnswer>> getAllQuestionAnswers() {
        List<QuestionAnswer> answers = questionAnswerService.getAllQuestionAnswers();
        return ResponseEntity.ok(answers);
    }

    // ID로 답변 조회
    @GetMapping("/{id}")
    public ResponseEntity<QuestionAnswer> getQuestionAnswerById(@PathVariable Long id) {
        Optional<QuestionAnswer> answer = questionAnswerService.getQuestionAnswerById(id);
        return answer.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // 사용자별 답변 조회
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByUserId(@PathVariable Long userId) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByUserId(userId);
        return ResponseEntity.ok(answers);
    }

    // 세션 타입별 답변 조회
    @GetMapping("/session-type/{sessionType}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersBySessionType(@PathVariable SessionType sessionType) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersBySessionType(sessionType);
        return ResponseEntity.ok(answers);
    }

    // 사용자별 + 세션 타입별 답변 조회
    @GetMapping("/user/{userId}/session-type/{sessionType}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByUserIdAndSessionType(
            @PathVariable Long userId, 
            @PathVariable SessionType sessionType) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByUserIdAndSessionType(userId, sessionType);
        return ResponseEntity.ok(answers);
    }

    // 정답/오답별 조회
    @GetMapping("/correctness/{isCorrect}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByCorrectness(@PathVariable Boolean isCorrect) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByCorrectness(isCorrect);
        return ResponseEntity.ok(answers);
    }

    // 사용자별 정답/오답 조회
    @GetMapping("/user/{userId}/correctness/{isCorrect}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByUserIdAndCorrectness(
            @PathVariable Long userId, 
            @PathVariable Boolean isCorrect) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByUserIdAndCorrectness(userId, isCorrect);
        return ResponseEntity.ok(answers);
    }

    // 특정 기간 내 답변 조회
    @GetMapping("/date-range")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByDateRange(startDate, endDate);
        return ResponseEntity.ok(answers);
    }

    // 사용자별 특정 기간 내 답변 조회
    @GetMapping("/user/{userId}/date-range")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersByUserIdAndDateRange(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersByUserIdAndDateRange(userId, startDate, endDate);
        return ResponseEntity.ok(answers);
    }

    // 사용자별 최근 답변 조회
    @GetMapping("/user/{userId}/recent")
    public ResponseEntity<List<QuestionAnswer>> getRecentQuestionAnswersByUserId(@PathVariable Long userId) {
        List<QuestionAnswer> answers = questionAnswerService.getRecentQuestionAnswersByUserId(userId);
        return ResponseEntity.ok(answers);
    }

    // 풀이 횟수별 조회
    @GetMapping("/solve-count/{minSolveCount}")
    public ResponseEntity<List<QuestionAnswer>> getQuestionAnswersBySolveCount(@PathVariable Integer minSolveCount) {
        List<QuestionAnswer> answers = questionAnswerService.getQuestionAnswersBySolveCount(minSolveCount);
        return ResponseEntity.ok(answers);
    }

    // 답변 저장
    @PostMapping
    public ResponseEntity<QuestionAnswer> createQuestionAnswer(@RequestBody QuestionAnswer questionAnswer) {
        try {
            QuestionAnswer savedAnswer = questionAnswerService.saveQuestionAnswer(questionAnswer);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedAnswer);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // 답변 업데이트
    @PutMapping("/{id}")
    public ResponseEntity<QuestionAnswer> updateQuestionAnswer(
            @PathVariable Long id, 
            @RequestBody QuestionAnswer questionAnswer) {
        try {
            QuestionAnswer updatedAnswer = questionAnswerService.updateQuestionAnswer(id, questionAnswer);
            return ResponseEntity.ok(updatedAnswer);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // 답변 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestionAnswer(@PathVariable Long id) {
        try {
            questionAnswerService.deleteQuestionAnswer(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 사용자별 정답률 조회
    @GetMapping("/user/{userId}/accuracy")
    public ResponseEntity<Double> getAccuracyByUserId(@PathVariable Long userId) {
        double accuracy = questionAnswerService.getAccuracyByUserId(userId);
        return ResponseEntity.ok(accuracy);
    }

    // 사용자별 세션 타입별 답변 개수 조회
    @GetMapping("/user/{userId}/session-type/{sessionType}/count")
    public ResponseEntity<Long> getAnswerCountByUserIdAndSessionType(
            @PathVariable Long userId, 
            @PathVariable SessionType sessionType) {
        Long count = questionAnswerService.getAnswerCountByUserIdAndSessionType(userId, sessionType);
        return ResponseEntity.ok(count);
    }

    // 테스트용 샘플 데이터 생성 엔드포인트
    @PostMapping("/sample-data")
    public ResponseEntity<String> createSampleData() {
        try {
            // 기존 Question을 가져와서 샘플 데이터 생성
            Optional<Question> question1 = questionService.getQuestionById(1L);
            Optional<Question> question2 = questionService.getQuestionById(2L);
            Optional<Question> question3 = questionService.getQuestionById(3L);
            
            if (question1.isEmpty() || question2.isEmpty() || question3.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                    .body("Required questions not found. Please ensure questions with IDs 1, 2, 3 exist.");
            }
            
            // 샘플 데이터 생성
            QuestionAnswer sample1 = new QuestionAnswer(
                1L, 
                question1.get(),
                LocalDateTime.now().minusHours(2), 
                SessionType.MAIN, 
                1, 
                "Sample answer 1", 
                true
            );
            
            QuestionAnswer sample2 = new QuestionAnswer(
                1L, 
                question2.get(),
                LocalDateTime.now().minusHours(1), 
                SessionType.REPEAT, 
                2, 
                "Sample answer 2", 
                false
            );
            
            QuestionAnswer sample3 = new QuestionAnswer(
                2L, 
                question3.get(),
                LocalDateTime.now().minusMinutes(30), 
                SessionType.INCORRECT, 
                1, 
                "Sample answer 3", 
                true
            );

            questionAnswerService.saveQuestionAnswer(sample1);
            questionAnswerService.saveQuestionAnswer(sample2);
            questionAnswerService.saveQuestionAnswer(sample3);

            return ResponseEntity.ok("Sample data created successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Failed to create sample data: " + e.getMessage());
        }
    }
}
