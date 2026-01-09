package src.methods;

import java.util.Scanner;

public class Airportcheckin {
//	*1. Airport Check-in Kiosk*
//
//	*Scenario*: Create a program that asks for a passenger’s age and travel class.
//	Determine if the passenger is eligible for priority boarding .
//	(e.g., children under 5, business class passengers, or elderly passengers above 65).
public static void main(String[] args) {
	passengerinfo();
	
}
static void passengerinfo() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the passenger's age=");
	int age= sc.nextInt();
	System.out.println("Enter the travel class of the passengers=");
	String travelclass= sc.next();
	
	if(age<=5 || age>=65 || travelclass=="business class") {
		System.out.println("The priority is given");
	}else {
		System.out.println("The priority is not given");
	}
}
}
