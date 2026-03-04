package com.raji.questionnaire.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIService {

    public String generateAnswer(String question, String referenceText) {
        if(referenceText==null || referenceText.isEmpty()) return "Not found in references.";
        return "Answer based on reference: " + referenceText.substring(0, Math.min(50, referenceText.length())) + "...";
    }
}