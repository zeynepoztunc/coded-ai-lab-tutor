package com.example.coded.repository;

import com.example.coded.dto.CodeReviewDTO;
import com.example.coded.model.CodeReview;
import com.example.coded.model.Course;
import com.example.coded.model.UploadedLab;
import com.example.coded.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CodeReviewRepository  extends JpaRepository<CodeReview, Long> {
    //burasi kesin duzeltilecek
    //@Query("SELECT s FROM UploadedLabS s JOIN s.students st WHERE st.id = :studentId")
    List<CodeReview> findByCommentedOn(@Param("commented_on") User id);

    @Query("SELECT cr FROM CodeReview cr WHERE cr.commentedOn = :commented_on AND cr.whoCommented = :who_commented AND cr.lineOfCode = :line_of_code AND cr.codeFileKey = :code_file_key")
    CodeReview findByCommentedOnWhoCommentedLineOfCodeFileKey(
            @Param("commented_on") User commentedOn,
            @Param("who_commented") User whoCommented,
            @Param("line_of_code") Long lineOfCode,
            @Param("code_file_key") String codeFileKey);

    @Query("SELECT cr FROM CodeReview cr WHERE cr.commentedOn = :commented_on AND cr.whoCommented = :who_commented AND cr.codeFileKey = :code_file_key")
    Optional<List<CodeReview>>  findByCommentedOnWhoCommentedFileKey(
            @Param("commented_on") User commentedOn,
            @Param("who_commented") User whoCommented,
            @Param("code_file_key") String codeFileKey);

    List<CodeReview> findByWhoCommented(@Param("who_commented") User id);



}
