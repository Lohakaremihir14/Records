package user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserDAO 
{
	Connection con;
	public  Connection conn() throws Exception
	{
		con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","U2","U2");
		return con;
	}
	public void insertUser(User_Credentials user) throws Exception
 	{
		PreparedStatement pstm=con.prepareStatement("INSERT INTO USER_CREDENTIALS VALUES(?,?,?,?)");
		pstm.setInt(1,user.id());
		pstm.setString(2,user.uname());
		pstm.setString(3,user.password());
		pstm.setString(4,user.city());
		pstm.execute();
		System.out.println("User Credentials added of  user "+user.uname());	
 	}
	public void display() throws Exception
	{
		Statement stm=con.createStatement();
		ResultSet rs=stm.executeQuery("SELECT * FROM USER_CREDENTIALS");
		while(rs.next())
			System.out.println(new User_Credentials(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4)));
	}
	public static void main(String[] args) throws Exception 
	{
		UserDAO  uDAO=new UserDAO();
		uDAO.conn();
		uDAO.insertUser(new User_Credentials(103,"mlohakare","mihir@123","NGP"));
		uDAO.display();
		
	}
}
