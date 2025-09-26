package com.example.employee;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
import org.springframework.batch.item.file.transform.FieldExtractor;
import org.springframework.batch.item.file.transform.BeanWrapperFieldExtractor;
import org.springframework.batch.item.support.ListItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import java.util.Collections;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Bean
    public Job exportEmployeeJob() {
        return jobBuilderFactory.get("exportEmployeeJob")
                .incrementer(new RunIdIncrementer())
                .flow(exportEmployeeStep())
                .end()
                .build();
    }

    @Bean
    public Step exportEmployeeStep() {
        return stepBuilderFactory.get("exportEmployeeStep")
                .<Employee, Employee>chunk(10)
                .reader(employeeItemReader())
                .writer(employeeItemWriter())
                .build();
    }

    @Bean
    public ListItemReader<Employee> employeeItemReader() {
        return new ListItemReader<>(employeeRepository.findAll());
    }

    @Bean
    public FlatFileItemWriter<Employee> employeeItemWriter() {
        BeanWrapperFieldExtractor<Employee> fieldExtractor = new BeanWrapperFieldExtractor<>();
        fieldExtractor.setNames(new String[]{"id", "username", "password", "expectedSalary", "name", "role"});

        DelimitedLineAggregator<Employee> lineAggregator = new DelimitedLineAggregator<>();
        lineAggregator.setDelimiter(",");
        lineAggregator.setFieldExtractor(fieldExtractor);

        return new FlatFileItemWriterBuilder<Employee>()
                .name("employeeItemWriter")
                .resource(new FileSystemResource("employees_report.csv"))
                .lineAggregator(lineAggregator)
                .headerCallback(writer -> writer.write("id,username,password,expectedSalary,name,role"))
                .build();
    }
}
