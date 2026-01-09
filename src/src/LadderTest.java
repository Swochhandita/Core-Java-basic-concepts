package src;

import java.util.Scanner;

public class LadderTest {
public static void main(String[] args) {
//	-----else if-----
//	#use to implement more than two conditions.
//	#syntax:
//		if(condition-1) {
//			
//		}else if(condition-2) {
//			
//		}else if(condition-3) {
//			
//		}---------
//		----------
//		----------
//		else {
//			
//		}
	//Source code
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the marks of the student=");
	int marks= sc.nextInt();
	if(marks>=80) {
		System.out.println("Distinction!!");
	}else if(marks>=60) {
		System.out.println("First Division");
	}else if(marks>=40) {
		System.out.println("Second Division");
	}else if(marks>=30) {
		System.out.println("Third Division");
	}else {
		System.out.println("Fail!!");
	}
}
}
