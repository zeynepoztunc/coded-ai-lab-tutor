package com.example.coded.repository;

import com.example.coded.model.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SectionRepository extends JpaRepository<Section,Long> {
    List<Section> findByCourseId(Long courseId);
   // @Query("SELECT s FROM Section s JOIN s.students st WHERE st.id = :studentId")
    //List<Section> findSectionsByStudentId(@Param("studentId") Long studentId);
    @Query("SELECT s FROM Section s JOIN s.students st WHERE st.id = :studentId")
    List<Section> findByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT s FROM Section s JOIN s.students st WHERE st.id = :studentId")
    List<Section> findSectionsByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT s FROM Section s WHERE s.course.id = :courseId AND s.number = :sectionNo")
    Section findByCourseIdAndNumber(@Param("courseId") Long courseId, @Param("sectionNo") String sectionNo);
}
