package src.assignmentAR;

import java.util.Scanner;

public class Showinginfoingoodformat {
	public static void main(String[] args) {
//		 Write a program to accept the roll, name, and nationality of the person and display those 
//		 values in good format way.
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the roll no=");
		int roll_no= sc.nextInt();
		
		System.out.println("Enter the name of person=");
		String name= sc.nextLine();
		sc.next();
		System.out.println("Enter the nationality of the person=");
		String nationality= sc.nextLine();
		
		System.out.println("The roll no of the person is: "+roll_no);
		System.out.println("The name of the person: "+name);
		System.out.println("The nationality of the person is: "+nationality);
	}

}
