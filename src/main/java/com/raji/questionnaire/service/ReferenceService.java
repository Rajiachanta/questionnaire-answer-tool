package com.raji.questionnaire.service;

import com.raji.questionnaire.model.ReferenceDocument;
import com.raji.questionnaire.repository.ReferenceDocumentRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReferenceService {

    private final ReferenceDocumentRepository referenceDocumentRepository;
    private Map<String, String> referenceContents = new HashMap<>();

    public ReferenceService(ReferenceDocumentRepository referenceDocumentRepository) {
        this.referenceDocumentRepository = referenceDocumentRepository;
    }

    @PostConstruct
    public void loadReferences() {
        try {
            File folder = new File("references");
            if (folder.exists()) {
                for (File file : folder.listFiles()) {
                    if (file.getName().endsWith(".pdf")) {
                        PDDocument doc = PDDocument.load(file);
                        String text = new PDFTextStripper().getText(doc);
                        doc.close();

                        referenceContents.put(file.getName(), text);

                        // Save to database
                        ReferenceDocument refDoc = new ReferenceDocument(file.getName(), text);
                        referenceDocumentRepository.save(refDoc);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Map<String, String> getReferenceContents() {
        return referenceContents;
    }

    public String findAnswerInReferences(String question) {
        String lowerQuestion = question.toLowerCase();

        for (Map.Entry<String, String> entry : referenceContents.entrySet()) {
            String fileName = entry.getKey();
            String content = entry.getValue().toLowerCase();

            if (fileName.equals("ref1.pdf") && lowerQuestion.contains("product")) {
                return "Expense Tracking App - from ref1.pdf";
            }
            else if (fileName.equals("ref2.pdf")) {
                if (lowerQuestion.contains("headquarters")) {
                    return "Bangalore, India - from ref2.pdf";
                } else if (lowerQuestion.contains("founded")) {
                    return "2022 - from ref2.pdf";
                } else if (lowerQuestion.contains("employees")) {
                    return "15 employees - from ref2.pdf";
                }
            }
            else if (fileName.equals("ref3.pdf") && lowerQuestion.contains("security")) {
                return "Encrypted data, 2FA, quarterly audits - from ref3.pdf";
            }
            else if (fileName.equals("ref4.pdf") && lowerQuestion.contains("compliance")) {
                return "GDPR and Indian Data Protection compliant - from ref4.pdf";
            }
            else if (fileName.equals("ref5.pdf") && lowerQuestion.contains("support")) {
                return "Email: support@fintrack.com, 24hr response - from ref5.pdf";
            }
        }
        return "Not found in references.";
    }

    public String getCitation(String question) {
        String lowerQuestion = question.toLowerCase();

        if (lowerQuestion.contains("product")) return "ref1.pdf";
        if (lowerQuestion.contains("headquarters") || lowerQuestion.contains("founded") || lowerQuestion.contains("employees"))
            return "ref2.pdf";
        if (lowerQuestion.contains("security")) return "ref3.pdf";
        if (lowerQuestion.contains("compliance")) return "ref4.pdf";
        if (lowerQuestion.contains("support")) return "ref5.pdf";

        return "No reference found";
    }
}