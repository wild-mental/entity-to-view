package entity.view.sample.eng_learning.service;

import entity.view.sample.eng_learning.entity.QuestionAnswer;
import entity.view.sample.eng_learning.entity.QuestionAnswer.SessionType;
import entity.view.sample.eng_learning.repository.QuestionAnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionAnswerService {

    private final QuestionAnswerRepository questionAnswerRepository;

    @Autowired
    public QuestionAnswerService(QuestionAnswerRepository questionAnswerRepository) {
        this.questionAnswerRepository = questionAnswerRepository;
    }

    // 모든 답변 조회
    public List<QuestionAnswer> getAllQuestionAnswers() {
        return questionAnswerRepository.findAll();
    }

    // ID로 답변 조회
    public Optional<QuestionAnswer> getQuestionAnswerById(Long id) {
        return questionAnswerRepository.findById(id);
    }

    // 사용자별 답변 조회
    public List<QuestionAnswer> getQuestionAnswersByUserId(Long userId) {
        return questionAnswerRepository.findByUserId(userId);
    }

    // 세션 타입별 답변 조회
    public List<QuestionAnswer> getQuestionAnswersBySessionType(SessionType sessionType) {
        return questionAnswerRepository.findBySessionType(sessionType);
    }

    // 사용자별 + 세션 타입별 답변 조회
    public List<QuestionAnswer> getQuestionAnswersByUserIdAndSessionType(Long userId, SessionType sessionType) {
        return questionAnswerRepository.findByUserIdAndSessionType(userId, sessionType);
    }

    // 정답/오답별 조회
    public List<QuestionAnswer> getQuestionAnswersByCorrectness(Boolean isCorrect) {
        return questionAnswerRepository.findByIsCorrect(isCorrect);
    }

    // 사용자별 정답/오답 조회
    public List<QuestionAnswer> getQuestionAnswersByUserIdAndCorrectness(Long userId, Boolean isCorrect) {
        return questionAnswerRepository.findByUserIdAndIsCorrect(userId, isCorrect);
    }

    // 특정 기간 내 답변 조회
    public List<QuestionAnswer> getQuestionAnswersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return questionAnswerRepository.findByTimestampBetween(startDate, endDate);
    }

    // 사용자별 특정 기간 내 답변 조회
    public List<QuestionAnswer> getQuestionAnswersByUserIdAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return questionAnswerRepository.findByUserIdAndTimestampBetween(userId, startDate, endDate);
    }

    // 사용자별 최근 답변 조회
    public List<QuestionAnswer> getRecentQuestionAnswersByUserId(Long userId) {
        return questionAnswerRepository.findByUserIdOrderByTimestampDesc(userId);
    }

    // 풀이 횟수별 조회
    public List<QuestionAnswer> getQuestionAnswersBySolveCount(Integer minSolveCount) {
        return questionAnswerRepository.findBySolveCountGreaterThan(minSolveCount);
    }

    // 답변 저장
    public QuestionAnswer saveQuestionAnswer(QuestionAnswer questionAnswer) {
        // timestamp가 없으면 현재 시간으로 설정
        if (questionAnswer.getTimestamp() == null) {
            questionAnswer.setTimestamp(LocalDateTime.now());
        }
        return questionAnswerRepository.save(questionAnswer);
    }

    // 답변 업데이트
    public QuestionAnswer updateQuestionAnswer(Long id, QuestionAnswer updatedQuestionAnswer) {
        Optional<QuestionAnswer> existingAnswer = questionAnswerRepository.findById(id);
        if (existingAnswer.isPresent()) {
            QuestionAnswer answer = existingAnswer.get();
            answer.setUserId(updatedQuestionAnswer.getUserId());
            answer.setTimestamp(updatedQuestionAnswer.getTimestamp());
            answer.setSessionType(updatedQuestionAnswer.getSessionType());
            answer.setSolveCount(updatedQuestionAnswer.getSolveCount());
            answer.setAnswerSubmitted(updatedQuestionAnswer.getAnswerSubmitted());
            answer.setIsCorrect(updatedQuestionAnswer.getIsCorrect());
            return questionAnswerRepository.save(answer);
        }
        throw new RuntimeException("QuestionAnswer not found with id: " + id);
    }

    // 답변 삭제
    public void deleteQuestionAnswer(Long id) {
        questionAnswerRepository.deleteById(id);
    }

    // 사용자별 정답률 계산
    public double getAccuracyByUserId(Long userId) {
        Long totalAnswers = questionAnswerRepository.countByUserId(userId);
        Long correctAnswers = questionAnswerRepository.countCorrectAnswersByUserId(userId);
        
        if (totalAnswers == 0) {
            return 0.0;
        }
        
        return (double) correctAnswers / totalAnswers * 100.0;
    }

    // 사용자별 세션 타입별 답변 개수 조회
    public Long getAnswerCountByUserIdAndSessionType(Long userId, SessionType sessionType) {
        return questionAnswerRepository.countByUserIdAndSessionType(userId, sessionType);
    }
}
