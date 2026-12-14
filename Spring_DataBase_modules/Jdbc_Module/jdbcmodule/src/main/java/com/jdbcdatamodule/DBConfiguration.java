package com.jdbcdatamodule;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class DBConfiguration {

    // Creating the JDBC configuration with URL, Username, Password.
    // Create the JdbcTemplate datasource using Bean Config

    @Bean
    public JdbcTemplate jdbcTemplate() {

        // Create the driver manager and establish the connection
        DriverManagerDataSource driverManager = new DriverManagerDataSource();
        driverManager.setUrl("jdbc:mysql://localhost:3306/Student");
        driverManager.setUsername("root");
        driverManager.setPassword("Ranjitha@2004");
        return new JdbcTemplate(driverManager);
    }
}
