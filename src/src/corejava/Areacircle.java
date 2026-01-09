package src.corejava;

import java.util.Scanner;

public class Areacircle {
public static void main(String[] args) {
	int r;
	float pi= 3.14f;
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter the value of radius=");
	r= sc.nextInt();
	float a= 3.14f*r*r;
	System.out.println("The value of the Area of the circle is= "+a);
}
}
