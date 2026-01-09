package src.assignmentAR;

public class LeapYear {
public static void main(String[] args) {
	// Write a program to calculate leap year.
	//Leap year has 366 days and occur in every 4 year so the conditions for the leap year are:
//	1. that year is divisible by 4.
//	2. that year is not divisible by 100 unless it is divided by 400.
	int year= 4000;
	if( (year%4==0 && year%100!=0)|| year%400==0) {
		System.out.println("The year "+year+" is a leap year.");
	}else {
		System.out.println("The enter year "+year+" is not a leap year");
	}
}
}
