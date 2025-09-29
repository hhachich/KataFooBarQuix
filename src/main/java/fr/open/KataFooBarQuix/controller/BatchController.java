package fr.open.KataFooBarQuix.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BatchController {

    // Injecter le JobLauncher et le Job de transformation
    private final JobLauncher jobLauncher;
    private final Job transformationJob;

    public BatchController(JobLauncher jobLauncher, Job transformationJob) {
        this.jobLauncher = jobLauncher;
        this.transformationJob = transformationJob;
    }

    // Endpoint pour lancer le job de transformation
    @GetMapping("/run-job")
    public String runJob() throws Exception {
        jobLauncher.run(transformationJob,
                new JobParametersBuilder()
                        .addLong("time", System.currentTimeMillis())
                        .toJobParameters());
        return "Job lancé !";
    }
}
