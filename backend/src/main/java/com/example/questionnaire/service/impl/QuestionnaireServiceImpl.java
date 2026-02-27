package com.example.questionnaire.service.impl;

import com.example.questionnaire.dto.QuestionnaireSubmitRequest;
import com.example.questionnaire.entity.QuestionnaireSubmission;
import com.example.questionnaire.mapper.QuestionnaireSubmissionMapper;
import com.example.questionnaire.service.QuestionnaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuestionnaireServiceImpl implements QuestionnaireService {

    private final QuestionnaireSubmissionMapper submissionMapper;

    @Override
    public QuestionnaireSubmission submit(QuestionnaireSubmitRequest request) {
        QuestionnaireSubmission submission = new QuestionnaireSubmission();
        submission.setRespondentName(request.getRespondentName().trim());
        submission.setCompanyId(request.getCompanyId());
        submission.setCreatedAt(LocalDateTime.now());
        submissionMapper.insert(submission);
        return submission;
    }
}
