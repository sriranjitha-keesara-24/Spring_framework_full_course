package com.annotations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class beansConfiguration {

    @Bean
    public Student student() {
        return new Student();
    }
}