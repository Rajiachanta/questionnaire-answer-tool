package com.raji.questionnaire.service;

import com.raji.questionnaire.model.GeneratedAnswer;
import com.raji.questionnaire.model.Question;
import com.raji.questionnaire.repository.GeneratedAnswerRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnswerService {

    private final ReferenceService referenceService;
    private final GeneratedAnswerRepository generatedAnswerRepository;

    public AnswerService(ReferenceService referenceService,
                         GeneratedAnswerRepository generatedAnswerRepository) {
        this.referenceService = referenceService;
        this.generatedAnswerRepository = generatedAnswerRepository;
    }

    public List<GeneratedAnswer> generateAnswers(List<Question> questions) {
        List<GeneratedAnswer> answers = new ArrayList<>();

        for (Question question : questions) {
            GeneratedAnswer answer = new GeneratedAnswer();
            answer.setQuestionText(question.getQuestionText());

            String answerText = referenceService.findAnswerInReferences(question.getQuestionText());
            String citation = referenceService.getCitation(question.getQuestionText());

            answer.setAnswer(answerText);
            answer.getCitations().add(citation);

            generatedAnswerRepository.save(answer);
            answers.add(answer);
        }

        return answers;
    }
}