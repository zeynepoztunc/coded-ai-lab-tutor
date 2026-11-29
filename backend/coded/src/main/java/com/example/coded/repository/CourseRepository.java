package com.example.coded.repository;

import com.example.coded.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
    @Query("SELECT c FROM Course c JOIN c.instructors i WHERE i.id = :instructor_id")
    List<Course> findByInstructorId(@Param("instructor_id") Long instructorId);

    @Override
    Optional<Course> findById(Long id);

/*
    Optional<> findDtoById(Long id);
*/

    //@Query("SELECT c FROM Course c JOIN c.students s WHERE s.id = :student_id")
    //List<Course> findByStudentId(@Param("student_id") Long studentId);
}
