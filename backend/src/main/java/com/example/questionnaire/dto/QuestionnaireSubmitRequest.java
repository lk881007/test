package com.example.questionnaire.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QuestionnaireSubmitRequest {

    @NotBlank(message = "姓名不能为空")
    private String respondentName;

    @NotNull(message = "公司不能为空")
    private Long companyId;
}
