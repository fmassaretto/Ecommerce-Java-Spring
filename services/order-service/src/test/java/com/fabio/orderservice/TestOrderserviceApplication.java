package com.fabio.orderservice;

import org.springframework.boot.SpringApplication;

public class TestOrderserviceApplication {

	static void main(String[] args) {
		SpringApplication.from(OrderserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
