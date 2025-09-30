package com.ql.candidate_screening.service;

import com.ql.candidate_screening.model.Company;
import com.ql.candidate_screening.payloads.CompanyDto;

import java.util.List;

public interface CompanyService {

    String registerCompany(CompanyDto companyDto);

    List<CompanyDto> getAllCompanies();

}
