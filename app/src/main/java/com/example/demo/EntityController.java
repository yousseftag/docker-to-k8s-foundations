package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Map;

@RestController
public class EntityController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Automatically create the table if it doesn't exist
    @PostConstruct
    public void init() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS messages (id INT AUTO_INCREMENT PRIMARY KEY, text VARCHAR(255))");
    }

    // Endpoint to write data
    @PostMapping("/addEntity")
    public String addEntity(@RequestParam String text) {
        jdbcTemplate.update("INSERT INTO messages (text) VALUES (?)", text);
        return "Successfully saved: '" + text + "' to the database!";
    }

    // Endpoint to read data
    @GetMapping("/getEntity")
    public List<Map<String, Object>> getEntity() {
        return jdbcTemplate.queryForList("SELECT * FROM messages");
    }
}
