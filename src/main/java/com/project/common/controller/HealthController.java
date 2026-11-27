package com.project.common.controller;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
public class HealthController {

    private static final int DB_VALID_TIMEOUT_SEC = 2;

    private final DataSource dataSource;

    @GetMapping("/health")
    public ResponseEntity<Void> health() {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/health/db")
    public ResponseEntity<Void> healthDb() {
        try (Connection conn = dataSource.getConnection()) {
            if (conn.isValid(DB_VALID_TIMEOUT_SEC)) {
                return ResponseEntity.noContent().build();
            }
            log.warn("health: DB connection is not valid");
        } catch (SQLException e) {
            log.warn("health: DB unavailable - {}", e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
}
