package com.company.converter;

import com.company.converter.config.RateProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
@EnableConfigurationProperties(RateProperties.class)
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public CommandLineRunner startupRunner(RateProperties rateProperties) {
		return args -> {
			log.info("=========================================================");
			log.info("Currency Conversion Service started successfully!");
			log.info("Configured conversion rates count: {}", 
					rateProperties.getRates() != null ? rateProperties.getRates().size() : 0);
			log.info("Endpoints ready: GET /api/converter, GET /api/info, GET /api/profile, GET /api/rates");
			log.info("=========================================================");
		};
	}
}
