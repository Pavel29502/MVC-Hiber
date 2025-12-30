package com.example.MVCHiber.Flyway;

import org.flywaydb.core.Flyway;

public class FlywayRunner {
    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/HiberDB", "postgres", "root")
                .load();

        flyway.migrate();
        System.out.println("Миграция бд готова");
    }
}
