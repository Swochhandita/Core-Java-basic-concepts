
package src.filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class TextFileWriteTest {
/*
 * a. FileWriter:Write
 * b. FileReader: Read
 */
	public static void main(String[] args) throws IOException {
		FileWriter file= new FileWriter("D://student.txt",true);// this true helps to append data in file in java
		file.write("Name = Sita Khatri\n");
		file.write("Age = 29\n");
		file.write("College = Patan Multiple Campus\n");
		file.write("phone number = 983383333\n");
		file.write("---------------------------------");
		file.close();
		
		System.out.println("----Success------");
		
	}
}
