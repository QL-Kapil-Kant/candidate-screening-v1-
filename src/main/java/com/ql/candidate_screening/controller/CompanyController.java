package com.ql.candidate_screening.controller;

import com.ql.candidate_screening.model.Company;
import com.ql.candidate_screening.payloads.ApiResponse;
import com.ql.candidate_screening.payloads.CompanyDto;
import com.ql.candidate_screening.service.CompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/company")
@RestController
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping("/register")
    ResponseEntity<ApiResponse<String>> registerCompany(@RequestBody CompanyDto companyDto) {
        String response = companyService.registerCompany(companyDto);
        return ResponseEntity.ok(new ApiResponse<>(200, true, "", response));
    }

    @GetMapping("/all")
    ResponseEntity<ApiResponse<List<CompanyDto>>> getAllCompanies() {
        List<CompanyDto> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(new ApiResponse<>(200,true,"",companies));
    }

}
