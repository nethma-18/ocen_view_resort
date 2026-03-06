package com.oceanview.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConfig {
    private static DatabaseConfig instance;
    private BasicDataSource dataSource;

    private DatabaseConfig() {
        Properties prop = new Properties();
        InputStream input = null;
        
        // Try multiple classloaders to find db.properties
        try {
            // Method 1: Thread context classloader (best for web apps)
            input = Thread.currentThread().getContextClassLoader().getResourceAsStream("db.properties");
            
            // Method 2: Fallback to this class's classloader
            if (input == null) {
                input = getClass().getClassLoader().getResourceAsStream("db.properties");
            }
            
            // Method 3: Fallback to WEB-INF/classes directly
            if (input == null) {
                System.err.println("CRITICAL: Cannot find db.properties on classpath!");
                return;
            }
            
            prop.load(input);
            input.close();

            dataSource = new BasicDataSource();
            dataSource.setDriverClassName(prop.getProperty("db.driver"));
            dataSource.setUrl(prop.getProperty("db.url"));
            dataSource.setUsername(prop.getProperty("db.username"));
            dataSource.setPassword(prop.getProperty("db.password"));
            
            // Pool configuration
            dataSource.setInitialSize(Integer.parseInt(prop.getProperty("db.pool.initialSize", "5")));
            dataSource.setMaxTotal(Integer.parseInt(prop.getProperty("db.pool.maxTotal", "20")));
            dataSource.setMaxIdle(Integer.parseInt(prop.getProperty("db.pool.maxIdle", "10")));
            dataSource.setMinIdle(Integer.parseInt(prop.getProperty("db.pool.minIdle", "5")));
            
            System.out.println("DatabaseConfig: Successfully connected to " + prop.getProperty("db.url"));
            
        } catch (IOException ex) {
            ex.printStackTrace();
            throw new RuntimeException("Failed to load database configuration", ex);
        }
    }

    public static synchronized DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("DataSource is not initialized");
        }
        return dataSource.getConnection();
    }
    
    public void close() {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
