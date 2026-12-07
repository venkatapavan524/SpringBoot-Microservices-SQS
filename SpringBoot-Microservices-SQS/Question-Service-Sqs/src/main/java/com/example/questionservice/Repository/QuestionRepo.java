package com.example.questionservice.Repository;


import com.example.questionservice.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);

    @Query(value = "SELECT * FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :noofquestions", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int noofquestions);

    @Query(value = "SELECT q.id FROM question q WHERE q.category=:category ORDER BY RANDOM() LIMIT :noofquestions", nativeQuery = true)
    List<Integer> findQuestionIds(String category, int noofquestions);
}
