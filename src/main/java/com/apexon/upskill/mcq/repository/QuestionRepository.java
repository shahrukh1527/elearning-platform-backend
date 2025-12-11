package com.apexon.upskill.mcq.repository;

import com.apexon.upskill.mcq.entity.Question;
import com.apexon.upskill.mcq.entity.QuestionLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Long> {

    @Query(value = "SELECT * FROM question WHERE topic_id = :topicId AND question_level = :level ORDER BY RAND() LIMIT :count", nativeQuery = true)
    List<Question> findRandomQuestionsByTopicId(@Param("topicId") Long topicId,@Param("level") QuestionLevel level, @Param("count") int count);

    @Query("SELECT COUNT(q) FROM Question q WHERE q.topicId = :topicId AND q.questionLevel = :level")
    long countByTopicAndLevel(@Param("topicId") Long topicId, @Param("level") QuestionLevel level);

}
