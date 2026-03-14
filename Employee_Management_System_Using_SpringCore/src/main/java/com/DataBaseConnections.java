package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")
public class DataBaseConnections {

	@Value("${mysqlurl}") // string inerpolletor syntax
	private String url;
	@Value("${mysqlusername}")
	private String username;
	@Value("${mysqlpassword}")
	private String password;
	@Value("${mysqlDriverClass}")
	private String driverClassName;

	public Connection mysqlDbConnection() {

		Connection connection = null;

		try {
			Class.forName(driverClassName);
			connection = DriverManager.getConnection(url, username, password);

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

		return connection;
	}

	@Override
	public String toString() {
		return "DataBaseConnections [url=" + url + ", username=" + username + ", password=" + password
				+ ", driverClassName=" + driverClassName + "]";
	}

}
