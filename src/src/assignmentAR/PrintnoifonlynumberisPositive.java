package src.assignmentAR;

import java.util.Scanner;

public class PrintnoifonlynumberisPositive {
public static void main(String[] args) {
	System.out.println("Enter an integer=");
	Scanner sc= new Scanner(System.in);
	int a=sc.nextInt();
	if(a<0) {
		System.out.println(a);
	}
}
}
