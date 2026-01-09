package src.Array;

import java.util.Scanner;

public class MultiDimensionalArray {
//Multi D- array
//data manage in row and columns form/matrix form.
//datatype[][] array_name= new datatype [rows][cols]
	public static void main(String[] args) {
		int mat[][]= new int[2][2];
		Scanner sc= new Scanner(System.in);
		//put data in array
		System.out.println("Enter the value of the matrix=");
		for(int i=0; i<2;i++) {
			for(int j=0; j<2; j++) {
				mat[i][j]=sc.nextInt();
			}
		}
		//get data from array
		for(int i=0; i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(mat[i][j]+ " ");
			}
			System.out.println();
		}
	}
}
