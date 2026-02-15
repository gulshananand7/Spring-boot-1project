package com.gulshan.simpleWebApps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.gulshan.simpleWebApps.controller," + "com.gulshan.simpleWebApps.service")
public class SimpleWebAppsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimpleWebAppsApplication.class, args);
	}

}
