package entity.view.sample.eng_learning.service;

import entity.view.sample.eng_learning.entity.Question;
import entity.view.sample.eng_learning.entity.Question.QuestionType;
import entity.view.sample.eng_learning.entity.Question.Category;
import entity.view.sample.eng_learning.entity.Question.DifficultyLevel;
import entity.view.sample.eng_learning.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    @Autowired
    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // 모든 문제 조회
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // ID로 문제 조회
    public Optional<Question> getQuestionById(Long id) {
        return questionRepository.findById(id);
    }

    // 문제 유형별 조회
    public List<Question> getQuestionsByType(QuestionType questionType) {
        return questionRepository.findByQuestionType(questionType);
    }

    // 카테고리별 조회
    public List<Question> getQuestionsByCategory(Category category) {
        return questionRepository.findByCategory(category);
    }

    // 난이도별 조회
    public List<Question> getQuestionsByDifficulty(DifficultyLevel difficultyLevel) {
        return questionRepository.findByDifficultyLevel(difficultyLevel);
    }

    // 문제 유형 + 카테고리별 조회
    public List<Question> getQuestionsByTypeAndCategory(QuestionType questionType, Category category) {
        return questionRepository.findByQuestionTypeAndCategory(questionType, category);
    }

    // 문제 유형 + 난이도별 조회
    public List<Question> getQuestionsByTypeAndDifficulty(QuestionType questionType, DifficultyLevel difficultyLevel) {
        return questionRepository.findByQuestionTypeAndDifficultyLevel(questionType, difficultyLevel);
    }

    // 카테고리 + 난이도별 조회
    public List<Question> getQuestionsByCategoryAndDifficulty(Category category, DifficultyLevel difficultyLevel) {
        return questionRepository.findByCategoryAndDifficultyLevel(category, difficultyLevel);
    }

    // 문제 유형 + 카테고리 + 난이도별 조회
    public List<Question> getQuestionsByTypeAndCategoryAndDifficulty(
            QuestionType questionType, Category category, DifficultyLevel difficultyLevel) {
        return questionRepository.findByQuestionTypeAndCategoryAndDifficultyLevel(questionType, category, difficultyLevel);
    }

    // 문제 문장 키워드 검색
    public List<Question> searchQuestionsByKeyword(String keyword) {
        return questionRepository.findByQuestionSentenceContaining(keyword);
    }

    // 랜덤 문제 조회
    public List<Question> getRandomQuestions(int limit) {
        return questionRepository.findRandomQuestions(limit);
    }

    // 특정 조건의 랜덤 문제 조회
    public List<Question> getRandomQuestionsByCategoryAndDifficulty(
            Category category, DifficultyLevel difficultyLevel, int limit) {
        return questionRepository.findRandomQuestionsByCategoryAndDifficulty(
                category.name(), difficultyLevel.name(), limit);
    }

    // 문제 저장
    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    // 문제 업데이트
    public Question updateQuestion(Long id, Question updatedQuestion) {
        Optional<Question> existingQuestion = questionRepository.findById(id);
        if (existingQuestion.isPresent()) {
            Question question = existingQuestion.get();
            question.setQuestionType(updatedQuestion.getQuestionType());
            question.setCategory(updatedQuestion.getCategory());
            question.setDifficultyLevel(updatedQuestion.getDifficultyLevel());
            question.setQuestionSentence(updatedQuestion.getQuestionSentence());
            question.setAnswerOptions(updatedQuestion.getAnswerOptions());
            question.setAnswerWritten(updatedQuestion.getAnswerWritten());
            question.setExplanation(updatedQuestion.getExplanation());
            return questionRepository.save(question);
        }
        throw new RuntimeException("Question not found with id: " + id);
    }

    // 문제 삭제
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

    // 문제 유형별 개수 조회
    public List<Object[]> getQuestionCountByType() {
        return questionRepository.countByQuestionType();
    }

    // 카테고리별 개수 조회
    public List<Object[]> getQuestionCountByCategory() {
        return questionRepository.countByCategory();
    }

    // 난이도별 개수 조회
    public List<Object[]> getQuestionCountByDifficulty() {
        return questionRepository.countByDifficultyLevel();
    }

    // 특정 카테고리의 특정 난이도 문제 개수
    public Long getQuestionCountByCategoryAndDifficulty(Category category, DifficultyLevel difficultyLevel) {
        return questionRepository.countByCategoryAndDifficultyLevel(category, difficultyLevel);
    }

    // 전체 문제 개수
    public long getTotalQuestionCount() {
        return questionRepository.count();
    }
}
