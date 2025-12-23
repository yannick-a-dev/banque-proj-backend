package com.banque_projet.banque.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.banque_projet.banque.repository")
public class PersistenceConfig {
}