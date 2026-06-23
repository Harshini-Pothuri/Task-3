package com.contacts;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;

public class DBUtil {

    private static HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/contactdb?useSSL=false&serverTimezone=UTC");
        config.setUsername("root");
        config.setPassword("Harshini@2007");   // ← your MySQL password
        config.setMaximumPoolSize(20);
        config.setConnectionTimeout(30000);
        config.setConnectionTestQuery("SELECT 1");
        dataSource = new HikariDataSource(config);
    }

    public static DataSource getDataSource() {
        return dataSource;
    }
}