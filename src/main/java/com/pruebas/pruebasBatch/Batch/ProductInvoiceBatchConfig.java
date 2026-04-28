package com.pruebas.pruebasBatch.Batch;


import com.pruebas.pruebasBatch.Entity.ProductInvoice;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobScope;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.listener.StepExecutionListener;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.database.builder.JpaItemWriterBuilder;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import java.nio.file.Files;
import java.nio.file.Path;

@EnableBatchProcessing
@Configuration
public class ProductInvoiceBatchConfig {

    @Bean
    @StepScope
    public FlatFileItemReader<ProductInvoice> productInvoiceItemReader(
            @Value("#{jobParameters['filePath']}") String filePath
    ) {

        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Job parameter 'filePath' is null or blank");
        }
        Path inputFile = Path.of(filePath).toAbsolutePath().normalize();

        if (!Files.exists(inputFile)) {
            throw new IllegalArgumentException("Input file does not exist: " + inputFile);
        }

        if (!Files.isRegularFile(inputFile)) {
            throw new IllegalArgumentException("Input path is not a regular file: " + inputFile);
        }

        if (!Files.isReadable(inputFile)) {
            throw new IllegalArgumentException("Input file is not readable: " + inputFile);
        }

        return new FlatFileItemReaderBuilder<ProductInvoice>()
                .name("productInvoiceItemReader")
                .resource(new FileSystemResource(filePath))
                .linesToSkip(1)
                .delimited()
                .names("originalInvoiceId",
                        "Branch",
                        "City",
                        "CustomerType",
                        "Gender",
                        "ProductLine",
                        "UnitPrice",
                        "Quantity",
                        "Tax5",
                        "Sales",
                        "Date",
                        "Time",
                        "Payment",
                        "Cogs",
                        "GrossMarginPercentage",
                        "GrossIncome",
                        "Rating")
                .fieldSetMapper(new BeanWrapperFieldSetMapper<ProductInvoice>() {
                    {
                        setTargetType(ProductInvoice.class);
                    }
                })
                .build();
    }
    @Bean
    public JpaItemWriter<ProductInvoice> productInvoiceItemWriter(EntityManagerFactory entityManagerFactory) {
        return new JpaItemWriterBuilder<ProductInvoice>()
                .entityManagerFactory(entityManagerFactory)
                .build();
    }

    @Bean
    public Step importProductInvoiceStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            FlatFileItemReader<ProductInvoice> productInvoiceItemReader,
            JpaItemWriter<ProductInvoice> productInvoiceItemWriter
    ) {
        return new StepBuilder("importProductInvoiceStep", jobRepository)
                .<ProductInvoice, ProductInvoice>chunk(100)
                .transactionManager(transactionManager)
                .reader(productInvoiceItemReader)
                .writer(productInvoiceItemWriter)
                .listener(new StepExecutionListener() {
                    @Override
                    public void beforeStep(StepExecution stepExecution) {
                        System.out.println("Job parameters: " + stepExecution.getJobParameters());
                        System.out.println("filePath: " + stepExecution.getJobParameters().getString("filePath"));
                    }
                })
                .build();
    }

    @Bean
    public Job importProductInvoiceJob(
            Step importProductInvoiceStep,
            JobRepository jobRepository
    ){
        return new JobBuilder("importProductInvoiceJob", jobRepository)
                .start(importProductInvoiceStep)
                .build();
    }
}
