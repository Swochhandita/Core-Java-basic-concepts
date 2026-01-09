package src.oops;

public class Employee {
//	Write a program that would print the information (name, year of joining, address) 
//	of three employees by creating a class named 'Employee'. The output should be as follows: 
//	Name 		Year of joining  	Address 	
//	Robert        1994      			64C- WallsStreat
//	Sam           2000      			68D- WallsStreat
//	John 		  1999 				26B- WallsStreat 

	String name;
	int yearofjoining;
	String address;
	void printinfo() {
		System.out.println(name +"\t\t"+yearofjoining+"\t\t\t"+address);
	}
}
