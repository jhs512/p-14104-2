package com.back.global.batch;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class BatchJobRunner implements ApplicationRunner {

    private final JobOperator jobOperator;
    private final Job numberWriterJob;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("Starting batch job with unique parameters...");

        // 매번 다른 파라미터를 사용하여 실행 (타임스탬프 기반)
        JobParameters jobParameters = new JobParametersBuilder()
                .addString("runTime", LocalDateTime.now().toString())
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        log.info("Job Parameters: {}", jobParameters);

        JobExecution execution = jobOperator.start(numberWriterJob, jobParameters);

        log.info("Batch job completed successfully! Execution ID: {}", execution.getId());
    }
}
