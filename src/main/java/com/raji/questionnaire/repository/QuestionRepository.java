package com.raji.questionnaire.repository;

import com.raji.questionnaire.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}