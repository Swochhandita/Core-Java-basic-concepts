package src.assignmentAR;

public class Asciicode {
public static void main(String[] args) {
//	 Write a program that receives an ASCII code (between 0 – 128) and display its character 
//	 [example: 97 (input) ->a(output)]
	//NOTE: Here we use the typecasting(explicit typecasting)
	int ascii= 85;
	char ch= (char)ascii;
	System.out.println("The ascii code "+ascii+" in character is= "+ch);
}
}
