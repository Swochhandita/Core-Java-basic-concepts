package src.filehandling;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;

public class FileTest {
	public static void main(String[] args) throws IOException {
		File file= new File("D:// hello.txt");
		System.out.println(file.exists());
		// create the folder
		File folder= new File("D://999folder");
		folder.mkdir();// make drive
		//get all the file names from folder
		String[] filenames= folder.list();
		System.out.println(Arrays.toString(filenames));// arrays.to string used to read string
//		for(String nm: filenames) {
//			if(nm.equals("student.txt")) {
//			//read file
//			}
//		}
		
		//get all files from folder
//		File files[]= folder.listFiles();// File is a return type
//		for(File fl: files) {
//			System.out.println(Files.readString(Path.of(fl.getAbsolutePath())));;
//		}
		
	// -----delete file-----
//		Files.delete(Path.of("D://student.txt"));
//		System.out.println("Delete Success");
		//-------------copy file-----------
		Files.copy(Path.of("D://999folder/student.txt"),Path.of("D://first.txt"),StandardCopyOption.REPLACE_EXISTING);
		System.out.println("---------Copy Success--------");
	}
	

}
