/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * SecurityIntegrationTest.java for testing the security configuration of the application.
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */

package com.snhu.mscs.cs600;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    /**
     * T09: Unauthenticated users should not
     * access protected application resources.
     */
    @Test
    void T15_unauthenticatedPageRedirectsToLogin()
            throws Exception {

        mockMvc.perform(
                        get("/")
                )
                .andExpect(status().isFound())
                .andExpect(
                        redirectedUrlPattern("/login*")
                );
    }
}
