package src.corejava;

import java.util.Scanner;

public class Division {
public static void main(String[] args) {
	int a;
	int b;
	Scanner sc= new Scanner (System.in);
	System.out.println("Enter the value of a:");
	a= sc.nextInt();
	System.out.println("Enter the value of b:");
	b= sc.nextInt();
	float d= a/b;
	System.out.println("The divided number of a and b is "+ d);
	
}
}
