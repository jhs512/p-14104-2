package com.back.global.batch;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.StepContribution;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

@Slf4j
@Component
public class NumberWriterTasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
        String fileName = "numbers.txt";
        String filePath = Paths.get(fileName).toAbsolutePath().toString();

        log.info("Starting to write numbers to file: {}", filePath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 1; i <= 100; i++) {
                writer.write(String.valueOf(i));
                writer.newLine();
            }
        } catch (IOException e) {
            log.error("Failed to write numbers to file", e);
            throw e;
        }

        log.info("Successfully wrote 100 numbers to {}", filePath);
        return RepeatStatus.FINISHED;
    }
}