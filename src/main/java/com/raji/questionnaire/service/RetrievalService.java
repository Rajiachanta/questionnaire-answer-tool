package com.raji.questionnaire.service;

import com.raji.questionnaire.model.ReferenceDocument;
import com.raji.questionnaire.repository.ReferenceDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RetrievalService {

    private final ReferenceDocumentRepository repository;

    public ReferenceDocument findBestMatch(String question) {
        List<ReferenceDocument> docs = repository.findAll();
        int maxScore = 0;
        ReferenceDocument best = null;

        for (ReferenceDocument doc : docs) {
            int score = keywordScore(question, doc.getContent());
            if (score > maxScore) {
                maxScore = score;
                best = doc;
            }
        }
        return best;
    }

    private int keywordScore(String question, String content) {
        int score = 0;
        for (String word : question.toLowerCase().split(" ")) {
            if (content.toLowerCase().contains(word)) score++;
        }
        return score;
    }
}