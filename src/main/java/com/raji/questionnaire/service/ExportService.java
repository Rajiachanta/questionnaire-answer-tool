package com.raji.questionnaire.service;

import com.raji.questionnaire.model.GeneratedAnswer;
import com.raji.questionnaire.model.Questionnaire;
import org.springframework.stereotype.Service;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

@Service
public class ExportService {

    public void exportToTextFile(Questionnaire questionnaire, List<GeneratedAnswer> answers, String filePath) throws Exception {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("Questionnaire: " + questionnaire.getName());
            writer.println("========================================");
            writer.println();

            int questionNumber = 1;
            for (GeneratedAnswer answer : answers) {
                writer.println("Question " + questionNumber + ": " + answer.getQuestionText());
                writer.println("Answer: " + answer.getAnswer());
                writer.println("Citations:");
                for (String citation : answer.getCitations()) {
                    writer.println("  - " + citation);
                }
                writer.println("----------------------------------------");
                writer.println();
                questionNumber++;
            }
        }
    }

    public String formatForDownload(Questionnaire questionnaire, List<GeneratedAnswer> answers) {
        StringBuilder sb = new StringBuilder();

        sb.append("Questionnaire: ").append(questionnaire.getName()).append("\n");
        sb.append("========================================\n\n");

        int questionNumber = 1;
        for (GeneratedAnswer answer : answers) {
            sb.append("Question ").append(questionNumber).append(": ").append(answer.getQuestionText()).append("\n");
            sb.append("Answer: ").append(answer.getAnswer()).append("\n");
            sb.append("Citations:\n");
            for (String citation : answer.getCitations()) {
                sb.append("  - ").append(citation).append("\n");
            }
            sb.append("----------------------------------------\n\n");
            questionNumber++;
        }

        return sb.toString();
    }
}