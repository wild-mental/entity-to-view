package entity.view.sample.eng_learning.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "question_answer")
public class QuestionAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_type", nullable = false)
    private SessionType sessionType;

    @Column(name = "solve_count", nullable = false)
    private Integer solveCount;

    @Column(name = "answer_submitted", nullable = false, length = 1000)
    private String answerSubmitted;

    @Column(name = "is_correct", nullable = false)
    private Boolean isCorrect;

    // 기본 생성자
    public QuestionAnswer() {}

    // 전체 생성자
    public QuestionAnswer(Long userId, Question question, LocalDateTime timestamp, SessionType sessionType, 
                         Integer solveCount, String answerSubmitted, Boolean isCorrect) {
        this.userId = userId;
        this.question = question;
        this.timestamp = timestamp;
        this.sessionType = sessionType;
        this.solveCount = solveCount;
        this.answerSubmitted = answerSubmitted;
        this.isCorrect = isCorrect;
    }

    // Getter와 Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public SessionType getSessionType() {
        return sessionType;
    }

    public void setSessionType(SessionType sessionType) {
        this.sessionType = sessionType;
    }

    public Integer getSolveCount() {
        return solveCount;
    }

    public void setSolveCount(Integer solveCount) {
        this.solveCount = solveCount;
    }

    public String getAnswerSubmitted() {
        return answerSubmitted;
    }

    public void setAnswerSubmitted(String answerSubmitted) {
        this.answerSubmitted = answerSubmitted;
    }

    public Boolean getIsCorrect() {
        return isCorrect;
    }

    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }

    @Override
    public String toString() {
        return "QuestionAnswer{" +
                "id=" + id +
                ", userId=" + userId +
                ", question=" + (question != null ? question.getId() : null) +
                ", timestamp=" + timestamp +
                ", sessionType=" + sessionType +
                ", solveCount=" + solveCount +
                ", answerSubmitted='" + answerSubmitted + '\'' +
                ", isCorrect=" + isCorrect +
                '}';
    }

    // SessionType enum
    public enum SessionType {
        MAIN, REPEAT, INCORRECT
    }
}
