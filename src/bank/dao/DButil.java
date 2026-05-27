package bank.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButil {
	
private static final String Driver = "com.mysql.cj.jdbc.Driver";
private static final String Url = "jdbc:mysql://localhost:3306/bank";
private static final String Username = "root";
private static final String Password = "root";

public static Connection makeConnection() {
	Connection con = null;
	try {
		Class.forName(Driver);
		con = DriverManager.getConnection(Url, Username, Password);
	} catch (ClassNotFoundException | SQLException e) {
		e.printStackTrace();
	}
	return con;
}

}
