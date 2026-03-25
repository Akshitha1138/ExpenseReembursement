package org.example.expensereembersement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;

@Configuration
class DBConfig {

    @Bean
    public Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/expense_db",
                "root",
                "akshitha123"
        );
    }
}