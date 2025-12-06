package com.back.global.batch;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class BatchConfiguration {

    private final NumberWriterTasklet numberWriterTasklet;

    @Bean
    public Job numberWriterJob(JobRepository jobRepository, Step numberWriterStep) {
        return new JobBuilder("numberWriterJob", jobRepository)
                .start(numberWriterStep)
                .build();
    }

    @Bean
    public Step numberWriterStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("numberWriterStep", jobRepository)
                .tasklet(numberWriterTasklet, transactionManager)
                .build();
    }
}