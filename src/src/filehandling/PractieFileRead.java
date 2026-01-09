package src.filehandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class PractieFileRead {
public static void main(String[] args) throws IOException {
	FileReader f= new FileReader("D://practice.txt");
	BufferedReader br= new BufferedReader(f);
	String line;
	while((line=br.readLine())!=null) {
		System.out.println(line);
	}
	f.close();
	
}
}
