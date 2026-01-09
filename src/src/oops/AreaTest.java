package src.oops;

import java.util.Scanner;

public class AreaTest {
public static void main(String[] args) {
	Area a= new Area();
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the value of the length=");
	int l= sc.nextInt();
	System.out.println("Enter the value of breadth=");
	int b= sc.nextInt();
	a.setDim(l, b);
	a.getArea();
}
}
