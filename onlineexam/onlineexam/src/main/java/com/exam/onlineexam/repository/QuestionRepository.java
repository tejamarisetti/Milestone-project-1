package com.exam.onlineexam.repository;

import com.exam.onlineexam.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // Fetch top 5 questions for a given subject
    List<Question> findTop5BySubject(String subject);
}
