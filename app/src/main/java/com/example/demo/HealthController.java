package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
public class HealthController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${HOSTNAME:unknown}")
    private String hostname;

    @GetMapping("/health")
    public String checkHealth() {
        try {
            // A simple query to prove the database is responding
            jdbcTemplate.execute("SELECT 1");
            return String.format("[Instance: %s] OK: Connected to MySQL Database!", hostname);
        } catch (Exception e) {
            return String.format("[Instance: %s] ERROR: Could not connect to Database. Reason: %s", hostname, e.getMessage());
        }
    }
}
