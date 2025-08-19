package entity.view.sample.eng_learning.repository;

import entity.view.sample.eng_learning.entity.QuestionAnswer;
import entity.view.sample.eng_learning.entity.QuestionAnswer.SessionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface QuestionAnswerRepository extends JpaRepository<QuestionAnswer, Long> {

    // 사용자별 답변 조회
    List<QuestionAnswer> findByUserId(Long userId);

    // 세션 타입별 답변 조회
    List<QuestionAnswer> findBySessionType(SessionType sessionType);

    // 사용자별 + 세션 타입별 답변 조회
    List<QuestionAnswer> findByUserIdAndSessionType(Long userId, SessionType sessionType);

    // 정답/오답별 조회
    List<QuestionAnswer> findByIsCorrect(Boolean isCorrect);

    // 사용자별 정답/오답 조회
    List<QuestionAnswer> findByUserIdAndIsCorrect(Long userId, Boolean isCorrect);

    // 특정 기간 내 답변 조회
    List<QuestionAnswer> findByTimestampBetween(LocalDateTime startDate, LocalDateTime endDate);

    // 사용자별 특정 기간 내 답변 조회
    List<QuestionAnswer> findByUserIdAndTimestampBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);

    // 사용자별 정답률 조회 (정답 개수)
    @Query("SELECT COUNT(qa) FROM QuestionAnswer qa WHERE qa.userId = :userId AND qa.isCorrect = true")
    Long countCorrectAnswersByUserId(@Param("userId") Long userId);

    // 사용자별 전체 답변 개수 조회
    Long countByUserId(Long userId);

    // 사용자별 세션 타입별 답변 개수 조회
    Long countByUserIdAndSessionType(Long userId, SessionType sessionType);

    // 최근 답변 조회 (사용자별, 개수 제한)
    List<QuestionAnswer> findByUserIdOrderByTimestampDesc(Long userId);

    // 풀이 횟수별 조회
    List<QuestionAnswer> findBySolveCountGreaterThan(Integer solveCount);
}
