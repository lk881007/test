package com.example.questionnaire.service;

import com.example.questionnaire.dto.QuestionnaireSubmitRequest;
import com.example.questionnaire.entity.QuestionnaireSubmission;

public interface QuestionnaireService {
    QuestionnaireSubmission submit(QuestionnaireSubmitRequest request);
}
