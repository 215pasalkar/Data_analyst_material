package com.ABCBank_ATM;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages ="com.ABCBank.ABCBank_ATM.Service")
		public class AbcBankAtmApplication {

	public static void main(String[] args) {
		SpringApplication.run(AbcBankAtmApplication.class, args);
	}

}
