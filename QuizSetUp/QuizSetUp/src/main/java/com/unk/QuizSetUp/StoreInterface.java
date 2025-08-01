package com.unk.QuizSetUp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StoreInterface extends JpaRepository<StoreResult,Integer> {


    @Query("FROM StoreResult WHERE s_id = :acid")
StoreResult fetchingResultRecord(@Param("acid") int id);

//    @Query(value = "SELECT * FROM StoreResult WHERE s_id = :acid", nativeQuery = true)
//    StoreResult fetchingResultRecord(@Param("acid")int idNo);


}
