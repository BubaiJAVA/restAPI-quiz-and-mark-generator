package com.unk.QustionSetUp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuestionRepo extends JpaRepository<Question,Integer> {

    @Query(value = "SELECT q_id FROM question WHERE cat = :category ORDER BY RAND() LIMIT :numq",
            nativeQuery = true)
    List<Integer> findQuestions(@Param("category")String cat, @Param("numq") int numq);

@Query("FROM Question WHERE q_id = :id")
    Question getFullQuestion(@Param("id") int qid);



@Query("SELECT q.correct FROM Question q WHERE q.q_id = :quesId")
    String findAnswer(@Param("quesId") int qid);
}
