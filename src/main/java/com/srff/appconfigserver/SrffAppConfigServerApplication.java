package com.srff.appconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class SrffAppConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SrffAppConfigServerApplication.class, args);
	}

}
