package com.example.questionnaire.service;

import com.example.questionnaire.entity.Company;

import java.util.List;

public interface CompanyService {
    List<Company> listCompanies();

    boolean existsById(Long id);
}
