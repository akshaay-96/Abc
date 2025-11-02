package com.main.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EurekaClientCApplication {

	public static void main(String[] args) {
		
		System.out.println("C");
		SpringApplication.run(EurekaClientCApplication.class, args);
	}

}
