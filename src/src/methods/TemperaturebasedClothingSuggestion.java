package src.methods;

import java.util.Scanner;

public class TemperaturebasedClothingSuggestion {
//	 *2. Temperature-Based Clothing Suggestion*
//
//	 *Scenario*: Accept a temperature input in Celsius. Suggest appropriate clothing:
//
//	 * Below 10°C: “Wear a heavy jacket.”
//	 * 10°C–20°C: “Wear a sweater.”
//	 * Above 20°C: “Light clothing is fine.”
public static void main(String[] args) {
	temperature();
}
static void temperature() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the temperature in celsius=");
	int celsius= sc.nextInt();
	if(celsius< 10) {
		System.out.println("Wear a heavy jacket");
	}else if( 10<=celsius && celsius<= 20) {
		System.out.println("Wear a sweater");
	}else {
		System.out.println("Light clothing is fine");
	}
}
}

