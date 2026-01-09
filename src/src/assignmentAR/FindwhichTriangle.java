package src.assignmentAR;

import java.util.Scanner;

public class FindwhichTriangle {
//	 Write a Program to accept three sides of triangle and display which kind of triangle is 
//	 formed.
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the first side of triangle= ");
		int a= sc.nextInt();
		System.out.println("Enter the second side of triangle= ");
		int b= sc.nextInt();
		System.out.println("Enter the third side of triangle= ");
		int c= sc.nextInt();
		if( a==b&&b==c&&a==c) {
			System.out.println("The triangle is equilateral triangle.");
		}else if(a==b||b==c||a==c) {
			System.out.println("The triangle is isosceles");
		}else {
			System.out.println("The triangle is scalene triangle");
		}
	}
	}
