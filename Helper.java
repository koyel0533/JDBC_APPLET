package com.example.congfig;

import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.datasource.impl.OracleDataSource;

public class Helper {

	public static Connection getConnection() throws SQLException {
		/*
		 * var connectionProperties = new Properties();
		 * connectionProperties.setProperty(OracleConnection.
		 * CONNECTION_PROPERTY_USER_NAME, userName);
		 * connectionProperties.setProperty(OracleConnection.
		 * CONNECTION_PROPERTY_PASSWORD, password);
		 */
		var oracleDataSource = new OracleDataSource();
		// oracleDataSource.setConnectionProperties(connectionProperties);
		oracleDataSource.setUser("scott");
		oracleDataSource.setPassword("tiger");
		oracleDataSource.setURL("jdbc:oracle:thin:@localhost:1521:XE");

		return oracleDataSource.getConnection();
	}

}
