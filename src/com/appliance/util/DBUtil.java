package com.appliance.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	private static Connection dbconn;
	private DBUtil() {}
	public static Connection getInstance() throws ClassNotFoundException {
		if(dbconn==null) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				String url="jdbc:oracle:thin:@localhost:1521:XE";
				String user="system";
				String password="admin";
				dbconn=DriverManager.getConnection(url,user,password);
			}
			catch(SQLException e) {
			    e.printStackTrace();
			}
		}
		return dbconn;
	}

}
