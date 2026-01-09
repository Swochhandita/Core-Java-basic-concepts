package src.oops;

import java.util.Scanner;

public class AverageTest {
public static void main(String[] args) {
	Average av= new Average();
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value of the first number=");
	int a= sc.nextInt();
	System.out.println("Enter the value of the Second number=");
	int b= sc.nextInt();
	System.out.println("Enter the value of the third number=");
	int c= sc.nextInt();
	av.calculateandprint(a,b,c);
	
	
	
}
}
