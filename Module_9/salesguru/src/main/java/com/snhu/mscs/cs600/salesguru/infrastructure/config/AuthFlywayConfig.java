/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * AuthFlywayConfig.java for configuring Flyway migrations for the authentication database.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.config;


import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.flyway.autoconfigure.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration(proxyBeanMethods = false)
public class AuthFlywayConfig {
    /**
     * Configures Flyway migrations for the authentication database.
     *
     * @param authDataSource The DataSource for the authentication database.
     * @return A FlywayMigrationStrategy that migrates both the main and authentication databases.
     */
    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy(
            @Qualifier("authDataSource") DataSource authDataSource) {

        return businessFlyway -> {

            // Migrate the existing Sales Guru database.
            businessFlyway.migrate();

            // Migrate the separate authentication database.
            Flyway authFlyway = Flyway.configure()
                    .dataSource(authDataSource)
                    .locations("classpath:db/migration/auth")
                    .baselineOnMigrate(false)
                    .load();

            authFlyway.migrate();
        };
    }
}
