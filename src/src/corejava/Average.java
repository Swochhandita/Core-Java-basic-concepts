package src.corejava;

import java.util.Scanner;

public class Average {
public static void main(String[] args) {
	int a;
	int b;
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter the first number=");
	a= sc.nextInt();
	System.out.println("Enter the second number=");
	b=sc.nextInt();
	int avg= (a+b)/2;
	System.out.println("The average of two numbers is="+ avg);
	
}
}
