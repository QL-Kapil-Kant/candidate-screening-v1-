package com.ql.candidate_screening.service;

import com.ql.candidate_screening.payloads.JobDto;

public interface JobService {

    String createJob(JobDto jobDto);

}
