package src.Array;

import java.util.Scanner;

//2.WAP to store and  print name of 6 cities.
public class PrintSixCities {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	String cities[]= new String[6];
	System.out.println("Enter the name of cities=");
	for(int i=0; i<6;i++) {
		cities[i]= sc.next();
	}
	System.out.println("cities names are:");
	for(String y: cities) {
		
		System.out.println(y);
	}
}
}
