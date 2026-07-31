package com.bartolito.clinica.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean(name = "clinicaDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.clinica")
    public DataSource clinicaDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "clinicaJdbcTemplate")
    public JdbcTemplate clinicaJdbcTemplate(@Qualifier("clinicaDataSource") DataSource ds) {
        return new JdbcTemplate(ds);
    }

    @Bean(name = "biDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.bi")
    public DataSource biDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "biJdbcTemplate")
    public JdbcTemplate biJdbcTemplate(@Qualifier("biDataSource") DataSource ds) {
        return new JdbcTemplate(ds);
    }

    @Bean(name = "lolfarDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.lolfar")
    public DataSource lolfarDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "lolfarJdbcTemplate")
    public JdbcTemplate lolfarJdbcTemplate(
            @Qualifier("lolfarDataSource") DataSource ds) {
        return new JdbcTemplate(ds);
    }
}
