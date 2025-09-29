package fr.open.KataFooBarQuix.batch;

import fr.open.KataFooBarQuix.service.TransformationService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.mapping.PassThroughLineMapper;
import org.springframework.batch.item.file.transform.LineAggregator;
import org.springframework.batch.item.file.transform.PassThroughLineAggregator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class TransformationBatchConfig {

    @Value("${batch.input.file}")
    private String inputFile;

    @Value("${batch.output.file}")
    private String outputFile;
    private final TransformationService transformationService;

    public TransformationBatchConfig(TransformationService transformationService) {
        this.transformationService = transformationService;
    }

    /**
     * Définit le reader pour lire les nombres depuis un fichier d'entrée
     * @return
     */
    @Bean
    public FlatFileItemReader<String> reader() {
        return new FlatFileItemReaderBuilder<String>()
                .name("numberReader")
                .resource(new FileSystemResource(inputFile))
                .lineMapper(lineMapper())
                .build();
    }

    /**
     * Définit le processor pour transformer les nombres en chaînes de caractères
     * @return
     */
    @Bean
    public ItemProcessor<String, String> processor() {
        return numberStr -> {
            int number = Integer.parseInt(numberStr.trim());
            return number + "\"" + transformationService.transform(number) + "\"";
        };
    }

    /**
     * Définit le writer pour écrire les résultats dans un fichier de sortie
     * @return
     */
    @Bean
    public FlatFileItemWriter<String> writer() {
        return new FlatFileItemWriterBuilder<String>()
                .name("resultWriter")
                .resource(new FileSystemResource(outputFile))
                .lineAggregator(lineAggregator())
                .build();
    }
    /**
     * Définit l'étape de transformation
     * @param jobRepository
     * @param transactionManager
     * @return
     */
    @Bean
    public Step transformationStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("transformationStep", jobRepository)
                .<String, String>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }

    /**
     * Définit le job de transformation
     * @param jobRepository
     * @param transformationStep
     * @return
     */
    @Bean
    public Job transformationJob(JobRepository jobRepository, Step transformationStep) {
        return new JobBuilder("transformationJob", jobRepository)
                .start(transformationStep)
                .build();
    }

    /**
     * Mappe les lignes du fichier d'entrée
     * @return
     */
    @Bean
    public LineMapper<String> lineMapper() {
        return new PassThroughLineMapper();
    }

    /**
     * Agrège les lignes pour le fichier de sortie
     * @return
     */
    @Bean
    public LineAggregator<String> lineAggregator() {
        return new PassThroughLineAggregator<>();
    }
}
