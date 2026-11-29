/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * AuthDataSourceConfig.java for configuring the authentication data source.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration(
        proxyBeanMethods = false)
public class AuthDataSourceConfig {
    /**
     * Configures the authentication data source properties.
     *
     * @return DataSourceProperties for the authentication data source.
     */
    @Bean(defaultCandidate = false)
    @Qualifier("auth")
    @ConfigurationProperties("app.auth.datasource")
    public DataSourceProperties authDataSourceProperties() {
        return new DataSourceProperties();
    }
    /**
     * Configures the authentication data source.
     *
     * @param authDataSourceProperties DataSourceProperties for the authentication data source.
     * @return DataSource for the authentication data source.
     */
    @Bean(name = "authDataSource", defaultCandidate = false)
    public DataSource authDataSource(@Qualifier("auth") DataSourceProperties authDataSourceProperties) {
        return authDataSourceProperties
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }
}
