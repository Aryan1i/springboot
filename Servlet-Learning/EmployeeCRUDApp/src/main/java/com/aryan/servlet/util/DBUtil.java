package com.aryan.servlet.util;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DBUtil {
	
	private DBUtil() {
		
	}
	
	private static Connection connection = null;
	
	static {
		HikariConfig config = new HikariConfig("db.properties");
		
		config.setJdbcUrl("jdbc:mysql://localhost:3308/springboot");
		config.setUsername("admin");
		config.setPassword("secretpassword");
		
		config.setDriverClassName("com.mysql.cj.jdbc.Driver");
		
        HikariDataSource datasource = new HikariDataSource(config);
        
        try {
			connection = datasource.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	 
	public static Connection getConnection(){
        return connection;
	}
}
