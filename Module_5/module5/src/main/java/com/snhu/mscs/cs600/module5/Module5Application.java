
/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 5-2 Activity: Implementing a Framework-Based Web Interface
 * Author: Bourama Mangara
 * Date: October 22, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module5;

import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.lumo.Lumo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@StyleSheet(Lumo.STYLESHEET)
@StyleSheet(Lumo.UTILITY_STYLESHEET)
public class Module5Application implements AppShellConfigurator {

	public static void main(String[] args) {
		SpringApplication.run(Module5Application.class, args);
	}

}
