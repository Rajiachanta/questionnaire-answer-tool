package com.raji.questionnaire.service;

import com.raji.questionnaire.model.Question;
import com.raji.questionnaire.model.Questionnaire;
import com.raji.questionnaire.repository.QuestionnaireRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionnaireService {

    private final QuestionnaireRepository questionnaireRepository;

    public QuestionnaireService(QuestionnaireRepository questionnaireRepository) {
        this.questionnaireRepository = questionnaireRepository;
    }

    public Questionnaire parseAndSave(MultipartFile file) throws Exception {
        Questionnaire questionnaire = new Questionnaire();
        questionnaire.setName(file.getOriginalFilename());

        List<Question> questions = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
        String line;

        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                questions.add(new Question(line));
            }
        }
        reader.close();

        questionnaire.setQuestions(questions);
        return questionnaireRepository.save(questionnaire);
    }
}