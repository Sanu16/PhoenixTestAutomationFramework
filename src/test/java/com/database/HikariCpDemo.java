package com.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.api.utils.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCpDemo {

	public static void main(String[] args) throws SQLException {

		HikariConfig hikariConfig = new HikariConfig();
		hikariConfig.setJdbcUrl(ConfigManager.getProperty("DB_URL"));
		hikariConfig.setUsername(ConfigManager.getProperty("DB_USER_NAME"));
		hikariConfig.setPassword(ConfigManager.getProperty("DB_PASWWORD"));
		hikariConfig.setMaximumPoolSize(10);
		hikariConfig.setMinimumIdle(2);
		hikariConfig.setIdleTimeout(10000);
		hikariConfig.setConnectionTimeout(10000);
		hikariConfig.setMaxLifetime(1800000);//30 min
		hikariConfig.setPoolName("Phoenix Test Automation Framework Pool");
		
		HikariDataSource ds= new HikariDataSource(hikariConfig);
		Connection conn =ds.getConnection();
		System.out.println(conn);
		Statement statment= conn.createStatement();
		ResultSet rs =statment.executeQuery("SELECT first_name, last_name,mobile_number from tr_customer;");
		while(rs.next()) {
			System.out.println(rs.getString("first_name")+ " "+rs.getString("last_name")+ " "+rs.getString("mobile_number"));
		}
		ds.close();
		
	}

}
