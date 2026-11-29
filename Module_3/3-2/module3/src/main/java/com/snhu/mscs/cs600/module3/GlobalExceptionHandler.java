/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * Module 3-2 Activity: Integrating Security Frameworks in Software Testing
 * Author: Bourama Mangara
 * Date: October 10, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.module3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidInput(
            IllegalArgumentException ex) {

        return buildResponse(ex.getMessage());
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Map<String, Object>> handleMissingParameter(
            MissingServletRequestParameterException ex) {

        return buildResponse(
                "Required field is missing: " + ex.getParameterName());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidType(
            MethodArgumentTypeMismatchException ex) {

        return buildResponse(
                "Invalid value for field: " + ex.getName());
    }

    private ResponseEntity<Map<String, Object>> buildResponse(
            String message) {

        Map<String, Object> body = Map.of(
                "timestamp", LocalDateTime.now().toString(),
                "status", 400,
                "error", "Bad Request",
                "message", message
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(body);
    }
}
