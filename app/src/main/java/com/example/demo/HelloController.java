package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
public class HelloController {

    @Value("${HOSTNAME:unknown}")
    private String hostname;

    @GetMapping("/hello")
    public String hello(HttpServletRequest request) {
        int port = request.getLocalPort();
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        return String.format("Hello! Instance: %s | Port: %d | Time: %s", hostname, port, time);
    }
}
