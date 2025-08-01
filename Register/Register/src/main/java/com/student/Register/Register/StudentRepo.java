package com.student.Register.Register;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepo extends JpaRepository<StudentRegistration,Integer> {

    @Query("FROM StudentRegistration WHERE student_id = :sid")

    StudentRegistration findStudent(@Param("sid") int sId);


//@Query("SELECT s.studentName FROM StudentRegistration s WHERE s.student_id = :ssid")

@Query("FROM StudentRegistration WHERE student_id = :ssid")
    StudentRegistration findStudentName(@Param("ssid")int studentid);
}


