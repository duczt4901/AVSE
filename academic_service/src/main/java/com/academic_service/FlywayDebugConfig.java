package com.academic_service;

import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayDebugConfig {

    @Bean
    CommandLineRunner flywayDebug(ApplicationContext context) {
        return args -> {
            System.out.println("=== FLYWAY DEBUG START ===");
            System.out.println("Has Flyway bean: " + context.containsBean("flyway"));

            String[] flywayBeans = context.getBeanNamesForType(Flyway.class);
            System.out.println("Flyway bean count: " + flywayBeans.length);
            for (String beanName : flywayBeans) {
                System.out.println("Flyway bean: " + beanName);
            }

            System.out.println("=== FLYWAY DEBUG END ===");
        };
    }
}