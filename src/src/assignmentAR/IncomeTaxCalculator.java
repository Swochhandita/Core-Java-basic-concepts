package src.assignmentAR;

import java.util.Scanner;

public class IncomeTaxCalculator {
//	Income Tax Calculator
//	Given an annual salary, apply progressive tax brackets using if-else-if:
//
//	Up to $10,000 – 0%
//
//	$10,001–$30,000 – 10%
//
//	$30,001–$60,000 – 20%
//
//	Above $60,000 – 30%
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the salary= ");
		int salary= sc.nextInt();
		if(salary<10000) {
			System.out.println(salary);
		}else if( 10001<= salary&& salary<=30000) {
			System.out.println(salary-(salary*0.1));
		}else if(30001<=salary && salary<=60000) {
			System.out.println(salary-(salary*0.2));
		}else {
			System.out.println(salary-(salary*0.3));
		}
		
	}
}
