package com.creatio.crm.framework.db.commons;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.creatio.crm.framework.utilies.DBUtil;

public class DBCommons extends DBUtil {

	public static List<Map<String, String>> readData(String Query) throws SQLException {
			List<Map<String, String>> data = new ArrayList<Map<String, String>>();
	
			ResultSet set = readDB(Query);
	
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
