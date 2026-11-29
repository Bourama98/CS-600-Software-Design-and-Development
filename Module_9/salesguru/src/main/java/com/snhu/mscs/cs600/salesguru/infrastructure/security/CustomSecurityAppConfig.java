/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * CustomSecurityAppConfig.java for configuring Spring Security for the application.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.security;

/**
 * Imports to allow for the configuration of our Custom Security Adapter with
 * the Spring Security Framework.
 */
import com.snhu.mscs.cs600.salesguru.web.view.LoginView;
import com.vaadin.flow.spring.security.VaadinSecurityConfigurer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * CustomSecurityAppConfig - 
 * 
 * Purpose:
 *      The purpose of this class is to configure the necessary parameters
 *      to enable Spring Security for our Web Application. This will allow
 *      for authentication and authorization of users to control access to
 *      our API.
 * 
 * Class Level Annotations:
 *      @Configuration - This tells the Spring Framework that this class
 *      is going to have configuration items that are pulled from other
 *      parts of the Framework.
 * 
 *      @EnableWebSecurity - This annotation enables web security features
 *      in Spring Security to allow for the implemenation of authentication
 *      and authorization of users. 
 * 
 * Sample Output: N/A
 *  
 * Constraints: N/A
 * 
 * Expected Results:
 *      The proper configuration of this class will require anyone
 *      trying to get data from an API endpoint to authenticate. However
 *      it will permit anyone to query the /version endpoint without hinderance.
 * 
 * Version              Author      Date            Description
 * ***********************************************************************
 *     1                 fjm        6-Oct-2025     Initial Creation
 */
@Configuration
@EnableWebSecurity
public class CustomSecurityAppConfig {

    /**
     * passwordEncoder - This is a bean the provides a utility method for
     * encoding a user submitted password to match for authentication.
     * 
     * @return A BCryptPasswordEncoder object that can be used to create a
     *         cryptographic hash of a password for secure storage.
     */
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * apiSecurity - This method configures the Spring Security framework
     * to allow for API-based authentication and authorization. It also
     * provides a default login page for the application.
     * @param http HttpSecurity object that is used to configure the Spring
     *             Security framework.
     * @return A SecurityFilterChain object that is used to configure the
     *         Spring Security framework.
     * @throws Exception If there is an error configuring the Spring Security
     *                   framework.
     */
    @Bean
    @Order(1)
    SecurityFilterChain apiSecurity(
            HttpSecurity http) throws Exception {

        http
                .securityMatcher("/api/**")
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/version")
                        .permitAll()
                        .anyRequest()
                        .authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }


    /**
     * vaadinSecurity - This method configures the Spring Security framework
     * to allow for Vaadin-based authentication and authorization. It also
     * provides a default login page for the application.
     *
     * @param http HttpSecurity object that is used to configure the Spring
     *             Security framework.
     * @return A SecurityFilterChain object that is used to configure the
     *         Spring Security framework.
     * @throws Exception If there is an error configuring the Spring Security
     *                   framework.
     */
    @Bean
    @Order(2)
    SecurityFilterChain vaadinSecurity(
            HttpSecurity http) throws Exception {

        http.with(
                VaadinSecurityConfigurer.vaadin(),
                configurer -> configurer.loginView(LoginView.class, "/")
        );

        return http.build();
    }
}