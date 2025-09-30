package com.ql.candidate_screening.controller;

import com.ql.candidate_screening.payloads.ApiResponse;
import com.ql.candidate_screening.payloads.JobDto;
import com.ql.candidate_screening.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/job")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @RequestMapping("/create")
    ResponseEntity<ApiResponse<String>> createJob(@RequestBody JobDto jobDto) {
        String response = jobService.createJob(jobDto);
        return ResponseEntity.ok(new ApiResponse<>(200,true,"",response));
    }


}
