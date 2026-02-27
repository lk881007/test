package com.example.questionnaire.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuestionnaireSubmitResponse {
    private Long submissionId;
    private String message;
}
