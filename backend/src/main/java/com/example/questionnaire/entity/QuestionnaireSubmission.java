package com.example.questionnaire.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("questionnaire_submission")
public class QuestionnaireSubmission {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String respondentName;

    private Long companyId;

    private LocalDateTime createdAt;
}
