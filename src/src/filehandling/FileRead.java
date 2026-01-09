package src.filehandling;

import java.io.FileInputStream;
import java.io.IOException;

public class FileRead {
public static void main(String[] args) throws IOException {
	FileInputStream file= new FileInputStream("D://first.txt");
	int data;
	while((data= file.read())!=-1) {
		System.out.print((char)data);// here the file.read return the integer value between the 0 to 255. In order 
// to convert integer number into the character we can use ((char)data).
	}
	
	
}
}
