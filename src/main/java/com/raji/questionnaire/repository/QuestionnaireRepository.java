package com.raji.questionnaire.repository;

import com.raji.questionnaire.model.Questionnaire;
import com.raji.questionnaire.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionnaireRepository extends JpaRepository<Questionnaire, Long> {
    List<Questionnaire> findByUser(User user);
}