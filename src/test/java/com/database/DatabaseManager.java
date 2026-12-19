package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.api.utils.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DatabaseManager {
	private static final String DB_URL = ConfigManager.getProperty("DB_URL");
	private static final String DB_USERNAME = ConfigManager.getProperty("DB_USER_NAME");
	private static final String DB_PASWWORD = ConfigManager.getProperty("DB_PASWWORD");
	private static final int MAXIMUM_POOL_SIZE = Integer.parseInt(ConfigManager.getProperty("MAXIMUM_POOL_SIZE"));
	private static final int MINIUM__IDLE_COUNT = Integer.parseInt(ConfigManager.getProperty("MINIUM__IDLE_COUNT"));
	private static final int CONNECTION_TIMEOUT_IN_SEC = Integer
			.parseInt(ConfigManager.getProperty("CONNECTION_TIMEOUT_IN_SEC"));
	private static final int MAX_LIFE_TIME_IN_MINS = Integer
			.parseInt(ConfigManager.getProperty("MAX_LIFE_TIME_IN_MINS"));
	private static final int IDLE_TIMEOUT_SEC = Integer.parseInt(ConfigManager.getProperty("IDLE_TIMEOUT_SEC"));
	private static final String HIKARI_CP_POOL_NAME = ConfigManager.getProperty("HIKARI_CP_POOL_NAME");

	private static HikariConfig hikariConfig;
	private volatile static HikariDataSource hikariDataSource = null; // to make sure hikari dataSource is only one, when ever
																// any changes are made in the variable all the threads
																// are aware of it

	private static Connection conn; // volatile is used to make sure the object is shared among all the thread
	// Any update that happens to this connection variable all the thread will be
	// aware of it

	private DatabaseManager() {

	}

	private static void intializePool() {
		if (hikariDataSource == null) { // First check with all the parallel thread will enter
			synchronized (DatabaseManager.class) { // Double check locking
				if (hikariDataSource == null) { // only and only for the first Connect Request
					HikariConfig hikariConfig = new HikariConfig();
					hikariConfig.setJdbcUrl(DB_URL);
					hikariConfig.setUsername(DB_USERNAME);
					hikariConfig.setPassword(DB_PASWWORD);
					hikariConfig.setMaximumPoolSize(MAXIMUM_POOL_SIZE);
					hikariConfig.setMinimumIdle(MINIUM__IDLE_COUNT);
					hikariConfig.setConnectionTimeout(CONNECTION_TIMEOUT_IN_SEC * 1000);
					hikariConfig.setIdleTimeout(IDLE_TIMEOUT_SEC * 1000);
					hikariConfig.setMaxLifetime(MAX_LIFE_TIME_IN_MINS * 60 * 1000);// 30 min
					hikariConfig.setPoolName(HIKARI_CP_POOL_NAME);
					hikariDataSource= new HikariDataSource(hikariConfig);
				}

			}

		}
	}
	
	public static Connection getConnection() throws SQLException {
		Connection connection = null;
		if(hikariDataSource==null) {
			intializePool(); //Automatic initialization of HIKARIDataSource
		}
		else if(hikariDataSource.isClosed()) {
			throw new SQLException("KIKARI DATA SOURCE IS CLOSED");
		}
		
			connection = hikariDataSource.getConnection();
		
		return connection;
	}
}
