package src.filehandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class CreateFile {
/*
 * ------For General Files-----
 * a. FileOutputStream -> write file
 * b. FileInputStream -> read file
 */
	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream("D://first.txt");
		file.write("Good Morning".getBytes());
		file.close();
		System.out.println("Success");
	}
}
