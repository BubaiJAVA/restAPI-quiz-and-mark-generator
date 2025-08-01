package com.unk.QuizSetUp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QuizDao extends JpaRepository<Quiz,Integer> {


   @Query("FROM Quiz WHERE student_id = :id")
    Quiz getQuizData(@Param("id") int id);

}
