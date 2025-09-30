package com.ql.candidate_screening.service.impl;

import com.ql.candidate_screening.model.Company;
import com.ql.candidate_screening.model.Job;
import com.ql.candidate_screening.payloads.JobDto;
import com.ql.candidate_screening.repository.CompanyRepository;
import com.ql.candidate_screening.repository.JobRepository;
import com.ql.candidate_screening.service.JobService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;

    public JobServiceImpl(JobRepository jobRepository, CompanyRepository companyRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    @Override
    public String createJob(JobDto jobDto) {

        long companyId = jobDto.getCompanyId();
        Optional<Company> company = companyRepository.findById(companyId);

        if(company.isEmpty()){
            return "Company not found";
        }


        Job job = new Job();
        job.setTitle(jobDto.getTitle());
        job.setDescription(jobDto.getDescription());
        job.setRequiredSkills(jobDto.getRequiredSkills());
        job.setLocation(jobDto.getLocation());

        job.setCompany(company.get());
        jobRepository.save(job);

        return "Job created successfully";
    }
}
