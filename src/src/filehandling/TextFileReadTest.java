package src.filehandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TextFileReadTest {
public static void main(String[] args) throws IOException, ClassNotFoundException, SQLException {
	/*
	 * a. FileWriter:Write
	 * b. FileReader: Read
	 */
	FileReader file= new FileReader("D://user1.csv");
	BufferedReader br= new BufferedReader(file);
	String line;
	br.readLine();
	while((line= br.readLine())!= null) {
		System.out.println(line);
		String[] data= line.split(",");
		//System.out.println(data[1]);
		// Create database and connect
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/filedata","root","2060");
		String sql= "insert into user1(fname, lname, age, city) values('"+data[1]+"','"+data[2]+"','"+data[3]+"','"+data[4]+"')";
		Statement stm= con.createStatement();
		stm.execute(sql);
		System.out.println("----success in adding data------");
		
	}
	
	
	
	
	
}
}
