/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 2-2 Activity: PostgreSQL Integration Using Spring Data JPA
 * Author: Bourama Mangara
 * Date: October 4, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module2;

// Imports necessary to enable the SpringBoot Application environment
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Module2Application - 
 * 
 * Purpose:
 *      The purpose of this class is to provide the startup sequence
 *		for the SpringBoot application. The annotation used demarks
 *		this class as being the entry point for SpringBoot and it 
 *		runs this application as a thread. 		
 * 
 * Sample Output: N/A
 * 
 * Constraints: N/A
 * 
 * Expected Results:
 * 		The application is run via Maven from the command line with:
 * 			mvn spring-boot:run
 * 		or by running Module2Application in IntelliJ IDEA.
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        29-Sep-2025     Initial Creation
 */
@SpringBootApplication
public class Module2Application {

	/**
	 * main - Method used to initialize the SpringBoot application
	 * environment.
	 * 
	 * @param args Array of Strings used to pass arguments to the function.
	 * 			However, this is not used in this application.
	 */
	public static void main(String[] args) {
		SpringApplication.run(Module2Application.class, args);
	}

}
