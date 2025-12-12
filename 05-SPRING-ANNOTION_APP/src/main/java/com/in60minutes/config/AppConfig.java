package com.in60minutes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.in60minutes.Robot;

@Configuration
@ComponentScan(basePackages = {"com.in60minutes","in.in60minutes.ano"})
public class AppConfig {

	public AppConfig() {
		System.out.println("AppConfig :: Constructor");
	}
	
	@Bean
	public Robot runRobot() {
		return new Robot();
	}
	

}
