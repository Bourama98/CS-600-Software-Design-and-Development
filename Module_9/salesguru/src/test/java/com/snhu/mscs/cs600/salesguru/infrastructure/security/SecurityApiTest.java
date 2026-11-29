/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SecurityApiTest.java for testing the security configuration of the API endpoints.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.security;

import com.snhu.mscs.cs600.salesguru.application.SalesGuruService;
import com.snhu.mscs.cs600.salesguru.domain.company.Company;
import com.snhu.mscs.cs600.salesguru.domain.representative.Representative;
import com.snhu.mscs.cs600.salesguru.web.APIController;
import com.snhu.mscs.cs600.salesguru.web.view.AboutView;
import com.snhu.mscs.cs600.salesguru.web.view.CompaniesView;
import com.snhu.mscs.cs600.salesguru.web.view.InvoicesView;
import com.snhu.mscs.cs600.salesguru.web.view.ItemsView;
import com.snhu.mscs.cs600.salesguru.web.view.LoginView;
import com.vaadin.flow.server.auth.AccessAnnotationChecker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.FilterChainProxy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.nio.charset.StandardCharsets;
import java.security.Principal;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringJUnitWebConfig(SecurityApiTest.TestConfig.class)
class SecurityApiTest {

    @Autowired
    private WebApplicationContext context;
    @Autowired
    private FilterChainProxy securityFilterChain;
    @MockitoBean
    private SalesGuruService service;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        reset(service);
        mvc = MockMvcBuilders.webAppContextSetup(context)
                .addFilters(securityFilterChain)
                .build();
    }
    /**
     * Test case for the /api/v1/version endpoint.
     * This test verifies that an anonymous user can access the version information.
     */
    @Test
    void SEC01_anonymousUserCanAccessVersion() throws Exception {
        mvc.perform(get("/api/v1/version"))
                .andExpect(status().isOk())
                .andExpect(content().string("Version-1.0"));
        verifyNoInteractions(service);
    }
   /**
     * Test case for the /api/v1/companies endpoint.
     * This test verifies that an anonymous user cannot access the companies information.
     */
    @Test
    void SEC02_anonymousUserCannotAccessCompanies() throws Exception {
        mvc.perform(get("/api/v1/companies"))
                .andExpect(status().isUnauthorized());
        verifyNoInteractions(service);
    }
   /**
     * Test case for the /api/v1/companies endpoint with valid basic authentication.
     * This test verifies that a user with valid credentials can access the companies information.
     */
    @Test
    void SEC03_validBasicCredentialsCanAccessCompanies() throws Exception {
        Company company = new Company();
        company.setCustomerNumber(12);
        company.setName("Example Company");
        when(service.listCompanies()).thenReturn(List.of(company));

        mvc.perform(get("/api/v1/companies").header(HttpHeaders.AUTHORIZATION, basic("test-user", "test-password")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].customerNumber").value(12))
                .andExpect(jsonPath("$[0].name").value("Example Company"));
        verify(service).listCompanies();
    }
    /**
      * Test case for the /api/v1/repsForCompany/{companyId} endpoint with valid basic authentication.
      * This test verifies that a user with valid credentials can access the representatives information for a specific company.
      */
    @Test
    void SEC04_authenticatedRequestReturnsRepresentativesForRequestedCompany() throws Exception {
        Representative representative = new Representative();
        representative.setRepresentativeId(34);
        representative.setCustomerNumber(12);
        representative.setFirst("Alex");
        representative.setDirectLine("555-0100");
        when(service.listRepresentativesForCompany(12)).thenReturn(List.of(representative));

        mvc.perform(get("/api/v1/repsForCompany/12")
                        .header(HttpHeaders.AUTHORIZATION, basic("test-user", "test-password")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].representativeId").value(34))
                .andExpect(jsonPath("$[0].customerNumber").value(12))
                .andExpect(jsonPath("$[0].first").value("Alex"))
                .andExpect(jsonPath("$[0].directLine").value("555-0100"));
        verify(service).listRepresentativesForCompany(12);
    }
   /**
     * Test case for access control annotations on Vaadin views.
     * This test verifies that public views are accessible without authentication,
     * while protected views require authentication.
     */
    @Test
    void SEC05_vaadinAccessAnnotationsDistinguishPublicAndProtectedViews() {
        AccessAnnotationChecker checker = new AccessAnnotationChecker();
        Principal authenticated = () -> "test-user";
        assertTrue(checker.hasAccess(AboutView.class, (Principal) null, role -> false));
        assertTrue(checker.hasAccess(LoginView.class, (Principal) null, role -> false));
        for (Class<?> view : List.of(CompaniesView.class, ItemsView.class, InvoicesView.class)) {
            assertFalse(checker.hasAccess(view, (Principal) null, role -> false));
            assertTrue(checker.hasAccess(view, authenticated, role -> false));
        }
    }
   /**
     * Test case for the /api/v1/companies endpoint with invalid basic authentication.
     * This test verifies that a user with invalid credentials cannot access the companies information.
     */
    @Test
    void SEC06_invalidBasicCredentialsAreRejected() throws Exception {
        mvc.perform(get("/api/v1/companies")
                        .header(HttpHeaders.AUTHORIZATION, basic("test-user", "wrong-password")))
                .andExpect(status().isUnauthorized());
        verifyNoInteractions(service);
    }

    private static String basic(String username, String password) {
        String credentials = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
    }
   /**
     * Test configuration for the SecurityApiTest.
     * This configuration sets up the necessary beans and security settings for testing.
     */
    @Configuration(proxyBeanMethods = false)
    @EnableWebMvc
    @EnableWebSecurity
    static class TestConfig {

        @Bean
        APIController apiController(SalesGuruService service) {
            return new APIController(service);
        }

        @Bean
        PasswordEncoder passwordEncoder() {
            return new CustomSecurityAppConfig().passwordEncoder();
        }

        @Bean
        UserDetailsService userDetailsService(PasswordEncoder encoder) {
            return new InMemoryUserDetailsManager(User.withUsername("test-user")
                    .password(encoder.encode("test-password"))
                    .roles("USER")
                    .build());
        }

        @Bean
        SecurityFilterChain apiSecurity(HttpSecurity http) throws Exception {
            return new CustomSecurityAppConfig().apiSecurity(http);
        }
    }
}
