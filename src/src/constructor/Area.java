package src.constructor;

import java.util.Scanner;

public class Area {
//	Write a program to print the area of a rectangle by creating a class named 'Area' taking the 
//	values of its length and breadth as parameters of its constructor and having a method named
//	'returnArea'which returns the area of the rectangle. Length and breadth of rectangle are 
//	entered through keyboard.
	int length;
	int breadth;
	Area(int l, int b){
		length= l;
		breadth= b;
	}
	int returnArea(){
		return length*breadth;
		}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value of the length= ");
		int a= sc.nextInt();
		System.out.println("Enter the value of the breadth= ");
		int b= sc.nextInt();
		Area aa= new Area(a,b);
		System.out.println("The area of the rectangle is= "+ aa.returnArea());
	}
}
