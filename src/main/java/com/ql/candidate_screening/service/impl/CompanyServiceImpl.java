package com.ql.candidate_screening.service.impl;

import com.ql.candidate_screening.mapper.CompanyMapper;
import com.ql.candidate_screening.model.Company;
import com.ql.candidate_screening.payloads.CompanyDto;
import com.ql.candidate_screening.repository.CompanyRepository;
import com.ql.candidate_screening.service.CompanyService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public String registerCompany(CompanyDto companyDto) {

        Company company = new Company();

        company.setName(companyDto.getName());
        company.setDescription(companyDto.getDescription());
        company.setWebsiteUrl(companyDto.getWebsiteUrl());

        companyRepository.save(company);

        return "Company registered successfully";
    }


    @Override
    public List<CompanyDto> getAllCompanies() {
        List<CompanyDto> companiesDto = CompanyMapper.toDtoList(companyRepository.findAll());
        return companiesDto;
    }

}
