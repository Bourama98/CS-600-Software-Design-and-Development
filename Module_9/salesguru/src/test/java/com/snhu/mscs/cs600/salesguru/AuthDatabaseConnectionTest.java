/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * AuthDatabaseConnectionTest.java for providing unit tests for the application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class AuthDatabaseConnectionTest {
    @Autowired
    @Qualifier("authDataSource")
    private DataSource authDataSource;
   /**
     * Test case to verify that the application can successfully connect to the authentication database.
     * This test checks if a connection can be established and if the correct database catalog is returned.
     *
     * @throws Exception if there is an error while trying to connect to the database.
     */
    @Test
    void shouldConnectToAuthDatabase() throws Exception {

        try (Connection connection =
                     authDataSource.getConnection()) {

            assertEquals(
                    "salesguru_auth",
                    connection.getCatalog()
            );
        }
    }
}
