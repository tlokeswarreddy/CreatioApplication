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

public class MysqlDBUtil {

	public static ResultSet readDB(String Query) throws SQLException {

		ResultSet dataset = null;

		Properties data = PropUtil.readData("Config.properties");

		String db_url = data.getProperty("mydb_url");
		String user = data.getProperty("mydb_username");
		String pass = data.getProperty("mydb_password");
		System.out.println(pass);
		System.out.println(user);

		Connection connect = DriverManager.getConnection(db_url, user, pass);

		dataset = connect.createStatement().executeQuery(Query);

		return dataset;

	}

	public static List<Map<String, String>> readData(String Qury) throws SQLException {
		List<Map<String, String>> data = new ArrayList<Map<String, String>>();

		ResultSet set = readDB(Qury);

		while (set.next()) {

			Map<String, String> rowdata = new HashMap<String, String>();

			for (int col = 1; col <= set.getMetaData().getColumnCount(); col++) {

				String columname = set.getMetaData().getColumnName(col);
				String columvalue = set.getString(col);

				rowdata.put(columname, columvalue);

			}

			data.add(rowdata);

		}

		return data;

	}

}
