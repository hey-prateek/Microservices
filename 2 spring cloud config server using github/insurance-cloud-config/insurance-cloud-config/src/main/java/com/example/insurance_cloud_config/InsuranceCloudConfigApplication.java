package com.example.insurance_cloud_config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class InsuranceCloudConfigApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsuranceCloudConfigApplication.class, args);
	}

}
