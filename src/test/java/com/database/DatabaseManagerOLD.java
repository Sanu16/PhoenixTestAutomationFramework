package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.api.utils.ConfigManager;

public class DatabaseManagerOLD {
	private static final String DB_URL = ConfigManager.getProperty("DB_URL");
	private static final String DB_USERNAME = ConfigManager.getProperty("DB_USER_NAME");
	private static final String DB_PASWWORD = ConfigManager.getProperty("DB_PASWWORD");
	private volatile static Connection conn; // volatile is used to make sure the object is shared among all the thread
	//Any update that happens to  this connection variable all the thread will be aware of it
	private DatabaseManagerOLD() {

	}

	public static void createConnection() throws SQLException {
		if (conn == null) { // First check with all the parallel thread will enter
			synchronized (DatabaseManagerOLD.class) { // Double check locking
				if (conn == null) { // only and only for the first Connect Request
					conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASWWORD);
					System.out.println(conn);
				}

			}

		}
	}
}
