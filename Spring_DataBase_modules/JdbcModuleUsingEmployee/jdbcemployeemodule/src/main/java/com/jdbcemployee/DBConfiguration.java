
package com.jdbcemployee;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class DBConfiguration {

    @Bean
    public JdbcTemplate jdbcTemplate() {

        DriverManagerDataSource driverManager = new DriverManagerDataSource();

        driverManager.setUrl("jdbc:mysql://localhost:3306/ranjithadb");
        driverManager.setUsername("root");
        driverManager.setPassword("Ranjitha@2004");

        return new JdbcTemplate(driverManager);
    }
}
