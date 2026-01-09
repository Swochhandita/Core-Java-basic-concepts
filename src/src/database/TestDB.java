package src.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDB {
public static void main(String[] args) throws ClassNotFoundException, SQLException {
	// Register driver
	Class.forName("com.mysql.cj.jdbc.Driver");
	// getConnection(url,un,psw)
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","2060");
//----- insert sql--------
//	//a) Write sql
//	String sql= "insert into user(Username, password) values('Gabbar','39203')";
//	
//	
//	//b) create statement/prepared statement
//	Statement stm= con.createStatement();
//	//c) execute sql
//	stm.execute(sql);
//	//d) close db
//	con.close();
//	System.out.println("-----Success---");
	
	
	
//	// ----delete sql-----
//	String sql = "delete from user where id=9";
//	Statement stm= con.createStatement();
//	stm.execute(sql);
//	System.out.println("-----Success-----");
//
	
//	//-------update sql-------
//	String psw= "handgive";
//	String sql= "update user set password= '"+psw+"' where username='Gabbar'";// to make dynamic
////write '"+psw+"' then only value given by user is shown.
//	Statement stm = con.createStatement();
//	stm.execute(sql);
//	System.out.println("----Success-----");
	
	//------select---------
//	String sql = "Select * from user";
//	Statement stm= con.createStatement();
//	ResultSet rs= stm.executeQuery(sql);
//	while(rs.next()) {
//		System.out.println("ID= "+ rs.getInt("id"));
//		System.out.println("Username= "+ rs.getString("username"));
//		System.out.println("Password= "+ rs.getString("password"));
//		System.out.println("---------");
//	}
//	System.out.println("----Success-----");
	
	
	
	
	String sql = "Select * from user where username='Gabbarss' And password='handgiverr'";
	Statement stm= con.createStatement();
	ResultSet rs= stm.executeQuery(sql);
	if(rs.next()) {
		System.out.println("The data is found...");
		System.out.println("ID= "+ rs.getInt("id"));
		System.out.println("Username= "+ rs.getString("username"));
		System.out.println("Password= "+ rs.getString("password"));
		System.out.println("---------");
		
	}else {
		System.out.println("The data not found...");
	}
}
}
