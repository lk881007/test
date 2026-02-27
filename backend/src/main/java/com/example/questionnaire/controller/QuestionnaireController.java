package com.example.questionnaire.controller;

import com.example.questionnaire.dto.QuestionnaireSubmitRequest;
import com.example.questionnaire.dto.QuestionnaireSubmitResponse;
import com.example.questionnaire.entity.QuestionnaireSubmission;
import com.example.questionnaire.service.CompanyService;
import com.example.questionnaire.service.QuestionnaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/questionnaires")
@RequiredArgsConstructor
public class QuestionnaireController {

    private final QuestionnaireService questionnaireService;
    private final CompanyService companyService;

    @PostMapping("/submit")
    @ResponseStatus(HttpStatus.CREATED)
    public QuestionnaireSubmitResponse submit(@RequestBody @Valid QuestionnaireSubmitRequest request) {
        if (!companyService.existsById(request.getCompanyId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "所选公司不存在");
        }
        QuestionnaireSubmission submission = questionnaireService.submit(request);
        return new QuestionnaireSubmitResponse(submission.getId(), "提交成功");
    }
}
