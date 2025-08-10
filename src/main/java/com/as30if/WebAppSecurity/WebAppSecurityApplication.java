package com.as30if.WebAppSecurity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableScheduling
public class WebAppSecurityApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(WebAppSecurityApplication.class, args);
		ConfigurableEnvironment environment = context.getEnvironment(); //to get the environment
		//System.out.println(environment.getActiveProfiles()[0]);
	}

	@Bean //to use external restapis
	public RestTemplate restTemplate(){
		return new RestTemplate();
	}

}
