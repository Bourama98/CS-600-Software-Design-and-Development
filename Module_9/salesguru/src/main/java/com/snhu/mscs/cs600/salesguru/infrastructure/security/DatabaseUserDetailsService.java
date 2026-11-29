/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * DatabaseUserDetailsService.java for providing user details service for authentication.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.infrastructure.security;

import org.jspecify.annotations.NullMarked;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;

@Service
public class DatabaseUserDetailsService
        implements UserDetailsService {

    private final JdbcTemplate jdbcTemplate;

    /**
     * Constructor for DatabaseUserDetailsService.
     *
     * @param authDataSource the DataSource for authentication
     */
    public DatabaseUserDetailsService(
            @Qualifier("authDataSource") DataSource authDataSource) {

        this.jdbcTemplate = new JdbcTemplate(authDataSource);
    }
    /**
     * Loads user details by username from the database.
     *
     * @param username the username of the user to load
     * @return UserDetails object containing user information
     * @throws UsernameNotFoundException if the user is not found
     */
    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        String sql = """
                SELECT username, password_hash, role, enabled
                FROM users
                WHERE username = ?
                """;

        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> User.withUsername(
                                    rs.getString("username"))
                            .password(rs.getString("password_hash"))
                            .roles(rs.getString("role"))
                            .disabled(!rs.getBoolean("enabled"))
                            .build(),
                    username
            );

        } catch (EmptyResultDataAccessException ex) {
            throw new UsernameNotFoundException(
                    "User not found", ex);
        }
    }
}