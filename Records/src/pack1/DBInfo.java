package pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public interface DBInfo 
{
//	public static String driver="oracle.jdbc.OracleDriver";
	public static String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
	public static String dbUsername = "U2";
	public static String dbPassword = "U2";
	
	public static void main(String[] args) {
		try {
			System.out.println("Connecting to the Database");
			Connection con = DriverManager.getConnection(URL,dbUsername, dbPassword);
			System.out.println("Connection Succesfull");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("Select * from emp");
			while(rs.next())
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3));
			con.close();
		} catch (Exception e) {
			System.out.println("Connection ERROR 404!!!");
		}
	}
}

