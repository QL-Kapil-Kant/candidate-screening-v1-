package com.ql.candidate_screening.mapper;

import com.ql.candidate_screening.model.Company;
import com.ql.candidate_screening.payloads.CompanyDto;

import java.util.List;
import java.util.stream.Collectors;

public class CompanyMapper {

    // Convert single Company to CompanyDto
    public static CompanyDto toDto(Company company) {
        CompanyDto dto = new CompanyDto();
        dto.setName(company.getName());
        dto.setDescription(company.getDescription());
        dto.setWebsiteUrl(company.getWebsiteUrl());
        return dto;
    }

    // Convert list of Company to list of CompanyDto
    public static List<CompanyDto> toDtoList(List<Company> companies) {
        return companies.stream()
                .map(CompanyMapper::toDto)
                .collect(Collectors.toList());
    }

}
