package com.creatio.crm.framework.utilies;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DBUtil {

	public static ResultSet readDB(String Query) throws SQLException {

		ResultSet dataset = null;

		Properties data = PropUtil.readData("Config.properties");

		String db_url = data.getProperty("db_url");
		String user = data.getProperty("db_username");
		String pass = data.getProperty("db_password");
		System.out.println(pass);
		System.out.println(user);

		Connection connect = DriverManager.getConnection(db_url, user, pass);

		dataset = connect.createStatement().executeQuery(Query);

		return dataset;

	}

	

}
