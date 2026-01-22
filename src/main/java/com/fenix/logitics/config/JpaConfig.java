package com.fenix.logitics.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class JpaConfig {
    // Keeping this class minimal intentionally.
    // JPA behavior is mainly controlled via application.yml
}
