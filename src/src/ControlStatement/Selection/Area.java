package src.ControlStatement.Selection;

import java.util.Scanner;

public class Area {
	public static void main(String[] args) {
//	WAP to print area of rectangle where value of l and b are not zero
		int l;
		int b;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of length=");
		l = sc.nextInt();
		System.out.println("Enter the value of the breadth=");
		b = sc.nextInt();

		if (l != 0 && b != 0) {
			int area = l * b;
			System.out.println("The area of the rectangle is=" + area);
		}

	}

}
