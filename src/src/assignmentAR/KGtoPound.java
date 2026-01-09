package src.assignmentAR;

import java.util.Scanner;

public class KGtoPound {
public static void main(String[] args) {
//	 Write a program that converts pounds into kg. The program prompts the user to enter 
//	 number of pounds, converts it to kg and displays the result [1 pound is 0.454 kg]
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the number of kg=");
	int kg= sc.nextInt();
	double pound= 0.454 *kg;
	System.out.println("The conversion of kg into pound is="+ pound);
	
}
}
