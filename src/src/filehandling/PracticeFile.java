package src.filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class PracticeFile {
public static void main(String[] args) throws IOException {
	FileWriter f= new FileWriter("D://practice.txt", true);
	f.write("Discover your own happiness");
	f.write("------------------");
	f.close();
	
	
	System.out.println("success");
}
}
