package com.example.config;

import com.example.lifecycle.LifecycleBean;
import com.example.repository.BeverageRepository;
import com.example.repository.FileBeverageRepository;
import com.example.repository.JdbcBeverageRepository;
import com.example.util.ExternalApiConfigLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
@ComponentScan("com.example")
@PropertySource("classpath:application.properties")
public class AppConfig {

    @Value("${repository.type}")
    private String repositoryType;

    @Bean
    public DataSource dataSource() {
        return new DriverManagerDataSource();
    }

    @Bean
    public ExternalApiConfigLoader externalApiConfigLoader() {
        return new ExternalApiConfigLoader();
    }

    @Bean(initMethod = "init", destroyMethod = "destroy")
    public LifecycleBean lifecycleBean() {
        return new LifecycleBean();
    }

    @Bean
    public BeverageRepository beverageRepository(
            DataSource ds,
            ExternalApiConfigLoader loader) {

        if ("jdbc".equals(repositoryType)) {
            return new JdbcBeverageRepository(ds);
        } else {
            return new FileBeverageRepository(loader.loadFilePath());
        }
    }
}
