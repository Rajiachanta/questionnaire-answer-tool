package com.raji.questionnaire.controller;

import com.raji.questionnaire.model.GeneratedAnswer;
import com.raji.questionnaire.model.Questionnaire;
import com.raji.questionnaire.service.ExportService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

@Controller
@SessionAttributes({"questionnaire", "answers"})
public class ExportController {

    private final ExportService exportService;

    public ExportController(ExportService exportService) {
        this.exportService = exportService;
    }

    @PostMapping("/export")
    public void exportAnswers(@RequestParam Map<String, String> allParams,
                              HttpServletResponse response) {
        try {
            response.setContentType("text/plain");
            response.setHeader("Content-Disposition", "attachment; filename=answers.txt");

            PrintWriter writer = response.getWriter();
            int qNum = 1;

            // Simple export from form data
            for (Map.Entry<String, String> param : allParams.entrySet()) {
                if (param.getKey().startsWith("answers")) {
                    writer.println("Question " + qNum + ":");
                    writer.println("Answer: " + param.getValue());
                    writer.println("---");
                    qNum++;
                }
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}