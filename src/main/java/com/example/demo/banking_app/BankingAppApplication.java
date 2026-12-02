package com.example.demo.banking_app; //scans packages for beans

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankingAppApplication {

	public static void main(String[] args) {SpringApplication.run(BankingAppApplication.class, args);}

}


//errors that could stem from here
//if app starts successfully but api returns 404
//check the following:
//is controller scanned inside package
//does it have @restController
//and is the mapping correct

