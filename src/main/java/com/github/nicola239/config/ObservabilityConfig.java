package com.github.nicola239.config;

import com.datastax.oss.driver.api.core.CqlSessionBuilder;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.cassandra.observability.ObservableCqlSessionFactoryBean;

@Configuration
public class ObservabilityConfig {

    @Bean
    public ObservableCqlSessionFactoryBean observableCqlSession(CqlSessionBuilder builder,
                                                                ObservationRegistry registry) {
        return new ObservableCqlSessionFactoryBean(builder, registry);
    }

    @Bean
    public ObservationRegistry observationRegistry() {
        return ObservationRegistry.create();
    }

}
