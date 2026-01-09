package src.Array;

import java.util.Scanner;

public class ArrayTest {
// Store and print age of 5 students.
	public static void main(String[] args) {
		int age[]= new int[5];
		
		Scanner sc= new Scanner( System.in);
		for(int i=0;i< age.length; i++) {// age.length for the size of the array.
			System.out.println("Enter your age= ");
			age[i]= sc.nextInt();
		}
		int totalsum=0;
		for(int x: age) {
			totalsum= totalsum+x;
			System.out.println(x);
			System.out.println("The sum is ="+ totalsum);
			
		}
	}
}
