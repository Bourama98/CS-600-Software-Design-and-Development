/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SalesguruApplication.java for starting the Spring Boot application context.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru;

// Imports necessary to enable the SpringBoot Application environment
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.vaadin.flow.theme.aura.Aura;

/**
 * SalesguruApplication - 
 * 
 * Purpose:
 *      The purpose of this class is to provide the startup sequence
 *              for the SpringBoot application. The annotation used demarks
 *              this class as being the entry point for SpringBoot and it 
 *              runs this application as a thread.              
 * 
 * Sample Output: N/A
 * 
 * Constraints: N/A
 * 
 * Expected Results:
 *              The application is run via Maven from the command line with:
 *                      mvn spring-boot:run
 *              or from the SpringBoot Dashboard in VSCode (the hexagon icon
 *              with the power-button symbol on the left-hand toolbar).
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        6-Oct-2025     Initial Creation
 */

@StyleSheet(Aura.STYLESHEET)
@SpringBootApplication
public class SalesguruApplication implements AppShellConfigurator {

	/**
     * main - Method used to initialize the SpringBoot application
     * environment.
     *
     * @param args Array of Strings used to pass arguments to the function.
     *                      However, this is not used in this application.
     */
	public static void main(String[] args) {
		SpringApplication.run(SalesguruApplication.class, args);
	}

}
