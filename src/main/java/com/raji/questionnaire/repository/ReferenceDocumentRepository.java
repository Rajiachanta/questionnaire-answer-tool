package com.raji.questionnaire.repository;

import com.raji.questionnaire.model.ReferenceDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ReferenceDocumentRepository extends JpaRepository<ReferenceDocument, Long> {
    Optional<ReferenceDocument> findByFileName(String fileName);
}