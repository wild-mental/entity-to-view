package entity.view.sample.eng_learning.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Entity
@Immutable
@Table(name = "question_stats_view")
public class QuestionStatsView {

    @Id
    @Column(name = "question_id")
    private Long questionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "question_type", nullable = false)
    private Question.QuestionType questionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private Question.Category category;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false)
    private Question.DifficultyLevel difficultyLevel;

    @Column(name = "total_solve_count", nullable = false)
    private Long totalSolveCount;

    @Column(name = "correct_solve_count", nullable = false)
    private Long correctSolveCount;

    @Column(name = "correct_rate", nullable = false)
    private BigDecimal correctRate;

    @Column(name = "avg_solve_attempts_per_user", nullable = false)
    private BigDecimal avgSolveAttemptsPerUser;

    @Column(name = "distinct_user_count", nullable = false)
    private Long distinctUserCount;

    // 기본 생성자
    public QuestionStatsView() {}

    // 전체 생성자
    public QuestionStatsView(Long questionId, Question.QuestionType questionType, 
                           Question.Category category, Question.DifficultyLevel difficultyLevel,
                           Long totalSolveCount, Long correctSolveCount, BigDecimal correctRate,
                           BigDecimal avgSolveAttemptsPerUser, Long distinctUserCount) {
        this.questionId = questionId;
        this.questionType = questionType;
        this.category = category;
        this.difficultyLevel = difficultyLevel;
        this.totalSolveCount = totalSolveCount;
        this.correctSolveCount = correctSolveCount;
        this.correctRate = correctRate;
        this.avgSolveAttemptsPerUser = avgSolveAttemptsPerUser;
        this.distinctUserCount = distinctUserCount;
    }

    // Getter 메서드들 (읽기 전용 뷰이므로 Setter는 제공하지 않음)
    public Long getQuestionId() {
        return questionId;
    }

    public Question.QuestionType getQuestionType() {
        return questionType;
    }

    public Question.Category getCategory() {
        return category;
    }

    public Question.DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public Long getTotalSolveCount() {
        return totalSolveCount;
    }

    public Long getCorrectSolveCount() {
        return correctSolveCount;
    }

    public BigDecimal getCorrectRate() {
        return correctRate;
    }

    public BigDecimal getAvgSolveAttemptsPerUser() {
        return avgSolveAttemptsPerUser;
    }

    public Long getDistinctUserCount() {
        return distinctUserCount;
    }

    @Override
    public String toString() {
        return "QuestionStatsView{" +
                "questionId=" + questionId +
                ", questionType=" + questionType +
                ", category=" + category +
                ", difficultyLevel=" + difficultyLevel +
                ", totalSolveCount=" + totalSolveCount +
                ", correctSolveCount=" + correctSolveCount +
                ", correctRate=" + correctRate +
                ", avgSolveAttemptsPerUser=" + avgSolveAttemptsPerUser +
                ", distinctUserCount=" + distinctUserCount +
                '}';
    }
}
