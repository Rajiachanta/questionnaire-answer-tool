package com.raji.questionnaire.controller;

import com.raji.questionnaire.model.GeneratedAnswer;
import com.raji.questionnaire.model.Questionnaire;
import com.raji.questionnaire.service.AnswerService;
import com.raji.questionnaire.service.QuestionnaireService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Controller
@RequestMapping("/questionnaire")
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;
    private final AnswerService answerService;

    public QuestionnaireController(QuestionnaireService questionnaireService,
                                   AnswerService answerService) {
        this.questionnaireService = questionnaireService;
        this.answerService = answerService;
    }

    @GetMapping("/upload")
    public String showUploadForm() {
        return "upload-form";
    }

    @PostMapping("/upload")
    public String uploadQuestionnaire(@RequestParam("file") MultipartFile file, Model model) {
        try {
            Questionnaire questionnaire = questionnaireService.parseAndSave(file);
            List<GeneratedAnswer> answers = answerService.generateAnswers(questionnaire.getQuestions());

            model.addAttribute("questionnaire", questionnaire);
            model.addAttribute("answers", answers);

            return "review-answers";
        } catch (Exception e) {
            model.addAttribute("error", "Error: " + e.getMessage());
            return "error";
        }
    }
}