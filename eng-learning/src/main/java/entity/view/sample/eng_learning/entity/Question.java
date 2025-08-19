package entity.view.sample.eng_learning.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "question_type", nullable = false, columnDefinition = "VARCHAR(50) COMMENT '빈칸 추론, 동의어 찾기, 주관식 문제'")
    private QuestionType questionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, columnDefinition = "VARCHAR(50) COMMENT '여행, 비즈니스, 일상, 학습'")
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false, columnDefinition = "VARCHAR(10) COMMENT 'A-B-C'")
    private DifficultyLevel difficultyLevel;

    @Column(name = "question_sentence", nullable = false, length = 1000, columnDefinition = "VARCHAR(1000) COMMENT '빈칸 표시, 밑줄 표시, 표시 없음, ex- \"I am very __________!\", \"I am very _powerful_!\", \"I have 3 legs and 4 arms, who am I?\"'")
    private String questionSentence;

    @Column(name = "answer_options", length = 500, columnDefinition = "VARCHAR(500) COMMENT '빈칸 정답, 동의어 정답, 정답 없음'")
    private String answerOptions;

    @Column(name = "answer_written", length = 500, columnDefinition = "VARCHAR(500) COMMENT '주관식 정답'")
    private String answerWritten;

    @Column(name = "explanation", length = 1000, columnDefinition = "VARCHAR(1000) COMMENT '문제 해설'")
    private String explanation;

    // 기본 생성자
    public Question() {}

    // 전체 생성자
    public Question(QuestionType questionType, Category category, DifficultyLevel difficultyLevel,
                   String questionSentence, String answerOptions, String answerWritten, String explanation) {
        this.questionType = questionType;
        this.category = category;
        this.difficultyLevel = difficultyLevel;
        this.questionSentence = questionSentence;
        this.answerOptions = answerOptions;
        this.answerWritten = answerWritten;
        this.explanation = explanation;
    }

    // Getter와 Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(DifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public String getQuestionSentence() {
        return questionSentence;
    }

    public void setQuestionSentence(String questionSentence) {
        this.questionSentence = questionSentence;
    }

    public String getAnswerOptions() {
        return answerOptions;
    }

    public void setAnswerOptions(String answerOptions) {
        this.answerOptions = answerOptions;
    }

    public String getAnswerWritten() {
        return answerWritten;
    }

    public void setAnswerWritten(String answerWritten) {
        this.answerWritten = answerWritten;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", questionType=" + questionType +
                ", category=" + category +
                ", difficultyLevel=" + difficultyLevel +
                ", questionSentence='" + questionSentence + '\'' +
                ", answerOptions='" + answerOptions + '\'' +
                ", answerWritten='" + answerWritten + '\'' +
                ", explanation='" + explanation + '\'' +
                '}';
    }

    // QuestionType enum
    public enum QuestionType {
        FILL_IN_BLANK("빈칸 추론"),
        SYNONYM_FINDING("동의어 찾기"),
        SUBJECTIVE("주관식 문제");

        private final String description;

        QuestionType(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // Category enum
    public enum Category {
        TRAVEL("여행"),
        BUSINESS("비즈니스"),
        DAILY_LIFE("일상"),
        LEARNING("학습");

        private final String description;

        Category(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    // DifficultyLevel enum
    public enum DifficultyLevel {
        A("초급"),
        B("중급"),
        C("고급");

        private final String description;

        DifficultyLevel(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
