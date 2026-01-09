package src.assignmentAR;

import java.util.Scanner;

public class Assignmentoperator {
public static void main(String[] args) {
//	 Write a program to relate two integers entered by user using = =or > or < sign
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the first number=");
	int a= sc.nextInt();
	System.out.println("Enter the seconf number=");
	int b= sc.nextInt();
	if(a==b) {
		System.out.println("The entered number are equal");
	}else if(a>b) {
		System.out.println("The first number is greater than second");
	}else {
		System.out.println("The second number is greater than first number.");
	}
}
}
