package com.nativesql;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.nativesql")
@EnableTransactionManagement
public class PatientNativeConfiguration {
    @Bean
    public DataSource getDataSource() {
        DriverManagerDataSource driverManager = new DriverManagerDataSource();
        driverManager.setDriverClassName("com.mysql.cj.jdbc.Driver");
        driverManager.setUrl("jdbc:mysql://localhost:3306/ranjithadb");
        driverManager.setUsername("root");
        driverManager.setPassword("Ranjitha@2004");
        return driverManager;
    }

    @Bean("entityManagerFactory")
    public LocalContainerEntityManagerFactoryBean getEntityManagerFactoryBean() {
        LocalContainerEntityManagerFactoryBean entitybean = new LocalContainerEntityManagerFactoryBean();
        entitybean.setDataSource(getDataSource());
        entitybean.setPackagesToScan("com.nativesql");
        entitybean.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        entitybean.setJpaProperties(hiberProperties());
        return entitybean;
    }

    @Bean("transactionManager")
    public PlatformTransactionManager createTransactionManager(
            LocalContainerEntityManagerFactoryBean entityManagerFactoryBean) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactoryBean.getObject());
        return transactionManager;
    }

    Properties hiberProperties() {
        Properties hiberPropertie = new Properties();
        hiberPropertie.setProperty("hibernate.hbm2ddl.auto", "update");
        hiberPropertie.setProperty("hibernate.show_sql", "true");
        return hiberPropertie;
    }

}
