/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 3-2 Activity: Integrating Security Frameworks in Software Testing
 * Author: Bourama Mangara
 * Date: October 10, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module3;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * This test class is used to verify that the Spring Boot application context loads successfully.
 * It is annotated with @SpringBootTest to indicate that it is a Spring Boot test and to provide
 * specific properties for the test environment.
 */
@SpringBootTest(properties = {
		"APP_USERNAME=testuser",
		"APP_PASSWORD=test-password-only",
})
class Module3ApplicationTests {

	@Test
	void contextLoads() {
	}

}
