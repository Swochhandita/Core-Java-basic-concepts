package src.oops;

public class Average {
	int num1;
	int num2;
	int num3;
//	Print the average of three numbers entered by user by creating a class named 'Average'
//	having a method to calculate and print the average.
	void calculateandprint(int a, int b, int c) {
		num1= a;
		num2= b;
		num3= c;
		double avg= (a+b+c)/3;
		System.out.println("The average of the given three numbers is= "+ avg);
	}
}
