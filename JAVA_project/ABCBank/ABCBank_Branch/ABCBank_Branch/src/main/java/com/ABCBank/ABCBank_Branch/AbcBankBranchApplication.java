package com.ABCBank.ABCBank_Branch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@EnableCaching  // Enable caching support
@ComponentScan(basePackages = "com.ABCBank.ABCBank_Branch.*")
public class AbcBankBranchApplication {

	public static void main(String[] args) {
		SpringApplication.run(AbcBankBranchApplication.class, args);
	}

}
