package src.methods;

import java.util.Scanner;

public class PrintAreaMethod {
	//1. no return type with no argument.
public static void main(String[] args) {
	
	
area();	
}
static void area() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the valus of length of rectangle=");
	int l= sc.nextInt();
	System.out.println("Enter the value of the breadth of the rectangle= ");
	int b= sc.nextInt();
	int a= l*b;
	System.out.println("The area of the rectangle is= "+ a);
	
}
}
