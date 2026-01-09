package src.assignmentAR;

import java.util.Scanner;

public class EmployeePayrollSystem {
//	Employee Payroll System**
//
//	*Problem Statement:*
//	A company needs a program to calculate the monthly salary of its employees. Each employee has a basic salary and may qualify for additional benefits based on their designation. Use control statements to determine the final salary.
//
//	*Requirements:*
//
//	* Input: Employee name, designation (Manager, Developer, Clerk), basic salary.
//	* Perks:
//
//	  * Manager: 30% HRA, 20% DA
//	  * Developer: 20% HRA, 15% DA
//	  * Clerk: 10% HRA, 5% DA
//	* Output: Employee name, designation, total salary.
//
//	*Constraints:*
//
//	* Use if-else or switch for designation-based calculation.
//	* Validate that basic salary is not negative.
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the name of employee= ");
		String name= sc.nextLine();
		System.out.println("Enter the designation of the employee=");
		String designation= sc.nextLine();
		System.out.println("Enter the basic salary of the employee= ");
		double basic = sc.nextDouble();
		if(basic<0) {
			System.out.println("Invalid Input");
		}
		double da = 0;
		double hra= 0;

		switch (designation) {
		case "Manager":
			hra=0.3* basic;
			da= 0.2*basic;
			break;
		case "Developer":
			hra= 0.2*basic;
			da= 0.15*basic;
			break;
		case "Clerk":
			hra= 0.1*basic;
			da= 0.05* basic;
			break;
		default: System.out.println("INVALID CHOICE");
		}
		double total= hra +da +basic;
		System.out.println("The name of the employeeis= "+name);
		System.out.println("The designation of the employee is= "+ designation);
		System.out.println("The total salary of the employee is= "+total);
		

	}

}
