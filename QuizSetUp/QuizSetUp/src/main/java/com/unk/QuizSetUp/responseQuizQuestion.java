package com.unk.QuizSetUp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface responseQuizQuestion extends JpaRepository<ResponseQuizSave,Integer>{


   @Query("SELECT r FROM ResponseQuizSave r WHERE r.s_id = :idd")
    List<ResponseQuizSave> getAttemptAnswers(@Param("idd")int sid);
}
