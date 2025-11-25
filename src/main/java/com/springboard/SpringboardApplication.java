package com.springboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

@SpringBootApplication
public class SpringboardApplication {
    public static void main(String[] args) {
        // Ensure a Postgres-compatible timezone ID is used (server rejects some legacy IDs)
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
        SpringApplication.run(SpringboardApplication.class, args);
    }
}
